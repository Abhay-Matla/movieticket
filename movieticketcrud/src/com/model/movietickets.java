package com.model;

import java.sql.Timestamp;

public class movietickets {
	private int id;
    private String userName;
    private String movieTitle;
    private java.sql.Timestamp showTime;
    private int seats;

    // No-argument constructor
    public movietickets() {}

	public movietickets(int id, String userName, String movieTitle, Timestamp showTime, int seats) {
		super();
		this.id = id;
		this.userName = userName;
		this.movieTitle = movieTitle;
		this.showTime = showTime;
		this.seats = seats;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getMovieTitle() {
		return movieTitle;
	}

	public void setMovieTitle(String movieTitle) {
		this.movieTitle = movieTitle;
	}

	public java.sql.Timestamp getShowTime() {
		return showTime;
	}

	public void setShowTime(java.sql.Timestamp showTime) {
		this.showTime = showTime;
	}

	public int getSeats() {
		return seats;
	}

	public void setSeats(int seats) {
		this.seats = seats;
	}

	@Override
	public String toString() {
		return "movietickets [id=" + id + ", userName=" + userName + ", movieTitle=" + movieTitle + ", showTime="
				+ showTime + ", seats=" + seats + "]";
	}
    

}
