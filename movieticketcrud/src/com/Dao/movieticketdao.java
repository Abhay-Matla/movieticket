package com.Dao;
import java.util.List;

import com.exceptions.MovieticketinvalidException;

import com.model.movietickets;
public interface movieticketdao {
	void save (movietickets movietickets);
	
	List<movietickets> findAll();
	
	movietickets findById(int id) throws MovieticketinvalidException;
	
	void update(movietickets movietickets) throws MovieticketinvalidException;
	
	void deleteById(int id) throws MovieticketinvalidException;

}




