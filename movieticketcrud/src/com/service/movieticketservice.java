package com.service;
import java.util.List;

import com.exceptions.MovieticketinvalidException;
import com.model.movietickets;
public interface movieticketservice {
	void addmovieticket(movietickets movietickets);
	List<movietickets>getAllmovies();
	movietickets getmovie(int id) throws MovieticketinvalidException;
	void updatemovie(movietickets movietickets) throws MovieticketinvalidException;
	void deletemovie(int id) throws MovieticketinvalidException;
}
	
