package com.kj.test.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kj.test.domain.Travel;
import com.kj.test.mapper.TravelMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TravelService {
	
	private final TravelMapper travelMapper;
	
	
	public List<Travel> getAllTravels() {
		
		return travelMapper.findAll();
	}
	
	  public Travel get(Long id) {
	        return travelMapper.findById(id);
	    }

	public List<Travel> search(String departure, String arrival, String seatClass, LocalDate startDate,
			LocalDate endDate) {
		
		return travelMapper.search(departure, arrival, seatClass, startDate, endDate);
	}

	public void delete(Long id) {
		travelMapper.delete(id);
		
	}

	public void update(Long id, Travel travel) {
		travel.setId(id);
		travelMapper.update(travel);
		
	}


}
