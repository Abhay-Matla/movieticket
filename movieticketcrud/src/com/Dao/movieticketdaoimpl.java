package com.Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.exceptions.MovieticketinvalidException;
import com.model.movietickets;

public class movieticketdaoimpl implements movieticketdao {

    private final String jdbcURL = "jdbc:mysql://localhost:3306/jfs_30";
    private final String jdbcUsername = "root";
    private final String jdbcPassword = "root";

    private static final String INSERT_SQL = "INSERT INTO movietickets (user_name, movie_title, show_time, seats) VALUES (?, ?, ?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT * FROM movietickets";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM movietickets WHERE id = ?";
    private static final String UPDATE_SQL = "UPDATE movietickets SET user_name = ?, movie_title = ?, show_time = ?, seats = ? WHERE id = ?";
    private static final String DELETE_SQL = "DELETE FROM movietickets WHERE id = ?";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }

    @Override
    public void save(movietickets ticket) {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_SQL)) {

            ps.setString(1, ticket.getUserName());
            ps.setString(2, ticket.getMovieTitle());
            ps.setTimestamp(3, ticket.getShowTime());
            ps.setInt(4, ticket.getSeats());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            // You can throw a runtime exception or handle it as per your design
        }
    }

    @Override
    public List<movietickets> findAll() {
        List<movietickets> tickets = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                movietickets ticket = mapResultSetToMovietickets(rs);
                tickets.add(ticket);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tickets;
    }

    @Override
    public movietickets findById(int id) throws MovieticketinvalidException {
        movietickets ticket = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ticket = mapResultSetToMovietickets(rs);
            } else {
                throw new MovieticketinvalidException("Ticket with id " + id + " not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new MovieticketinvalidException("Database error: " + e.getMessage());
        }
        return ticket;
    }

    @Override
    public void update(movietickets ticket) throws MovieticketinvalidException {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, ticket.getUserName());
            ps.setString(2, ticket.getMovieTitle());
            ps.setTimestamp(3, ticket.getShowTime());
            ps.setInt(4, ticket.getSeats());
            ps.setInt(5, ticket.getId());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new MovieticketinvalidException("Update failed, ticket id " + ticket.getId() + " not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new MovieticketinvalidException("Database error: " + e.getMessage());
        }
    }

    @Override
    public void deleteById(int id) throws MovieticketinvalidException {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new MovieticketinvalidException("Delete failed, ticket id " + id + " not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new MovieticketinvalidException("Database error: " + e.getMessage());
        }
    }

    private movietickets mapResultSetToMovietickets(ResultSet rs) throws SQLException {
        movietickets ticket = new movietickets();
        ticket.setId(rs.getInt("id"));
        ticket.setUserName(rs.getString("user_name"));
        ticket.setMovieTitle(rs.getString("movie_title"));
        ticket.setShowTime(rs.getTimestamp("show_time"));
        ticket.setSeats(rs.getInt("seats"));
        return ticket;
    }
}
