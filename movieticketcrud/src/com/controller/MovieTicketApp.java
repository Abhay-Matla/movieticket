package com.controller;

import java.sql.Timestamp;
import java.util.List;

import com.exceptions.MovieticketinvalidException;
import com.model.movietickets;
import com.service.movieticketservice;
import com.service.movieticketserviceimpl;

public class MovieTicketApp {
    public static void main(String[] args) {
        movieticketservice service = new movieticketserviceimpl();

        // Add movie tickets
        service.addmovieticket(new movietickets(1,"John Doe", "Avengers", Timestamp.valueOf("2025-10-22 19:30:00"), 3));
        service.addmovieticket(new movietickets(2,"Jane Smith", "Inception", Timestamp.valueOf("2025-10-23 21:00:00"), 2));
        service.addmovieticket(new movietickets(3, "Alice Johnson", "Matrix", Timestamp.valueOf("2025-10-24 18:00:00"), 4));

        System.out.println("Movie tickets saved successfully");

        // Get all movie tickets
        List<movietickets> allTickets = service.getAllmovies();
        System.out.println("All tickets:");
        for (movietickets ticket : allTickets) {
            System.out.println(ticket);
        }

        // Find by id
        int searchId = 2;  // change as needed
        System.out.println("Fetching ticket with id " + searchId);
        try {
            movietickets ticket = service.getmovie(searchId);
            System.out.println("Ticket found: " + ticket);
        } catch (MovieticketinvalidException e) {
            System.err.println(e.getMessage());
        }

        // Update ticket
        System.out.println("Updating ticket with id 1");
        try {
            // Assuming movietickets has a constructor with id (or you can setId)
            movietickets updatedTicket = new movietickets(1, "John Doe", "Avengers: Endgame", Timestamp.valueOf("2025-10-22 20:00:00"), 5);
            service.updatemovie(updatedTicket);
            System.out.println("Ticket updated successfully");
        } catch (MovieticketinvalidException e) {
            System.err.println(e.getMessage());
        }

        // Delete by id
        int deleteId = 3;
        System.out.println("Deleting ticket with id " + deleteId);
        try {
            service.deletemovie(deleteId);
            System.out.println("Ticket deleted successfully");
        } catch (MovieticketinvalidException e) {
            System.err.println(e.getMessage());
        }
    }
}
