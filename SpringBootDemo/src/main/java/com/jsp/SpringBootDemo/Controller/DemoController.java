package com.jsp.SpringBootDemo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.SpringBootDemo.Dto.User;

@RestController
public class DemoController {

	//REST API to accept only request from clients(no input)
	
	@GetMapping("/demo")
	public String getMessage() {
		return "Hii..Good AfterNoon";
	}
	
	@GetMapping("/info")
	public String getInfo(@RequestParam String name, @RequestParam int age) {
		return "NAME : "+name+" AGE : "+age;
	}
	
	@PostMapping("/data")
	public User createUser(@RequestBody User user) {
		return user;
	}
}





//@Controller :- controller class--consist handler method and return response as view

//@RestController :- @Controller + @ResponseBody