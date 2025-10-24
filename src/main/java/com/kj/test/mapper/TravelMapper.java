package com.kj.test.mapper;

import java.time.LocalDate;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.kj.test.domain.Travel;

@Mapper
public interface TravelMapper {
	
	int insert(Travel travel);	
	Travel findById(@Param("id") Long id);
	List<Travel> findAll();
	List<Travel> search(
			@Param("departure") String departure,
			@Param("arrival") String arrival,
			@Param("seatClass") String seatClass,
			@Param("startDate") LocalDate startDate,
			@Param("endDate") LocalDate endDate);
	int update(Travel travel);
	int delete(@Param("id") Long id);

}
