package com.service;

import java.util.List;

import com.Dao.movieticketdao;
import com.Dao.movieticketdaoimpl;
import com.exceptions.MovieticketinvalidException;
import com.model.movietickets;


public class movieticketserviceimpl implements movieticketservice {

	movieticketdao obj= new movieticketdaoimpl();
	@Override
	public void addmovieticket(movietickets movietickets) {
		// TODO Auto-generated method stub
		obj.save(movietickets);
		

	}

	@Override
	public List<movietickets> getAllmovies() {
		// TODO Auto-generated method stub
		return obj.findAll();
	}

	@Override
	public movietickets getmovie(int id) throws MovieticketinvalidException {
		// TODO Auto-generated method stub
		return obj.findById(id);
	}



	@Override
	public void deletemovie(int id) throws MovieticketinvalidException {
		// TODO Auto-generated method stub
		obj.deleteById(id);
		
	}

	@Override
	public void updatemovie(movietickets movietickets) throws MovieticketinvalidException {
		// TODO Auto-generated method stub
		obj.update(movietickets);
		
	}

}
