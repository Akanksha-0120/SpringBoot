package com.jsp.WeatherReportWebService.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.WeatherReportWebService.Dto.Weather;
import com.jsp.WeatherReportWebService.Repository.WeatherRepository;

@Service
public class WeatherService {

	@Autowired
	WeatherRepository repo;
	
	//to insert or store WeatherRepository obj to DB
	
	public Weather insertWeather(Weather w) {
		return repo.save(w);
	}
	
	public List<Weather> getAllWeather(){
		return repo.findAll();
	}
	
	public Weather getWeatherById(int id) {
		Optional<Weather> opt=repo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			return null;
		}
	}
	
	public String updateWeather(int id, String condt, String temp) {
		Weather w=getWeatherById(id);
		
		if(w!=null) {
			w.setConds(condt);
			w.setTemp(temp);
			
			repo.save(w);
			
			return "Updation done";
		}
		
		else {
			return "Weather Report with ID : "+id+" is not found.";
		}
	}
	
	
	public String deleteWeather(int id) {
		Weather w=getWeatherById(id);
		
		if(w!=null) {
			repo.delete(w);
			return "Weather report removed successfully";
		}
		
		else {
			return "Weather Report with Id : "+id+" is not found";
		}
	}
	
	public List<Weather> getAllByCity(String city){
		return repo.findByCity(city);
	}
	
	public String updateConditonsByTemp(String condt,String temp) {
		int rows=repo.updateCondtByTemp(condt, temp);
		
		if(rows==0) {
			return "Updation failed";
		}
		
		else {
			return rows+" weather reports updated";
		}
		
	}
	
}
