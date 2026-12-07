package com.jsp.WeatherReportWebService.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.jsp.WeatherReportWebService.Dto.Weather;

import jakarta.transaction.Transactional;

public interface WeatherRepository extends JpaRepository<Weather,Integer> {
	
	@Query("select w from Weather w where w.city=?1")
	public List<Weather> findByCity(String city);

	@Modifying
	@Transactional
	@Query("update Weather w set w.conds=?1 where w.temp=?2")
	public int updateCondtByTemp(String condt,String temp);
	
	//all inherited methods are present here
}
