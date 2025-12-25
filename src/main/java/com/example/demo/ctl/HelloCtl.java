package com.example.demo.ctl;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.User;

@RestController
@RequestMapping("/api")
public class HelloCtl {

	
	
	
//	@GetMapping("/getm")
//	public String helloGet() {
//		return "Hello Request mapping get method program";
//	}
//	
//	@PostMapping("/postm")
//	public String helloPost(@RequestParam(name = "fname")String firstname,
//			                @RequestParam(name = "lname")String lastname) {
//		
//		StringBuffer sb = new StringBuffer();
//		sb.append(firstname);
//		sb.append(lastname);
//		return sb.toString();
//	}
//	
//	@PostMapping(value = "/userdata")
//	public String helloPut(@RequestBody User user) {
//		return user.toString();
//	}
//	@PostMapping(value = "/userdata2")
//	public String rawData(@RequestBody User user) {
//		return user.toString();
//		
//	}
//	
//	@PostMapping(value = "/postm2")
//	public String helloPost2(@RequestParam(name = "age") int age,
//							@RequestParam(name = "address") String address,
//							@RequestParam(name = "amount") double amount){
//		
//		StringBuffer sb = new StringBuffer();
//		sb.append(age);
//		sb.append(address);
//		sb.append(amount);
//		return sb.toString();
//	}
//	
//	
//	
//	@DeleteMapping("/deletem")
//	public String helloDelete() {
//		return "Hello Request mapping delete method program";
//	}
	
}
