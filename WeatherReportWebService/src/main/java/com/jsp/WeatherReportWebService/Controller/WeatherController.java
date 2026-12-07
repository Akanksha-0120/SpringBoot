package com.jsp.WeatherReportWebService.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.WeatherReportWebService.Dto.Weather;
import com.jsp.WeatherReportWebService.Service.WeatherService;

@RestController
public class WeatherController {

	@Autowired
	WeatherService ws;
	
	@PostMapping("/weather")
		public Weather saveWaetherReport(@RequestBody  Weather w) {
			return ws.insertWeather(w);
		}
	
	@GetMapping("/weather")
	public List<Weather> getAllWeatherReports(){
		return ws.getAllWeather();
	}
	
	@GetMapping("/byid")
	public Weather getWeatherReportByid(@RequestParam int id) {
		return ws.getWeatherById(id);
	}
	
	@PutMapping("/weather")
	public String updateWeatherReport(@RequestParam int id, @RequestParam String condt, @RequestParam String temp) {
		return ws.updateWeather(id, condt, temp);
	}
	
	@DeleteMapping("/weather")
	public String deleteWeatherReportBydId(@RequestParam int id) {
		return ws.deleteWeather(id);
	}
	
	@GetMapping("/city")
	public List<Weather> getWeatherReportByCity(@RequestParam String city) {
		return ws.getAllByCity(city);
	}
	
	@PutMapping("/condt")
	public String updateCondsByTemp(@RequestParam String condt, @RequestParam String temp) {
		return ws.updateConditonsByTemp(condt, temp);
	}
	
}
	

