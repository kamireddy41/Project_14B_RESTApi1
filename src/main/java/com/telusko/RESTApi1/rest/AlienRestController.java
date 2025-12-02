package com.telusko.RESTApi1.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AlienRestController 
{

//	@GetMapping("/getalien")
//	public ResponseEntity<Alien> getAliendInfo()
//	{
//		Alien alien=new Alien(101,"Harsh", "Udaipur");
//		return new ResponseEntity<Alien>(alien, HttpStatus.OK);
//	}
	
	@GetMapping("/getalien")
	public Alien getAliendInfo()
	{
		Alien alien=new Alien(101,"Harsh", "Udaipur");
		return alien;
	}
}
