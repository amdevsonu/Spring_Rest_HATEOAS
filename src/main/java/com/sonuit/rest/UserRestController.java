package com.sonuit.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import com.sonuit.binding.User;

@RestController
public class UserRestController {
	@GetMapping("/user")
	public ResponseEntity<User> getUser(){
		User user = new User(101, "sonu", "sonu@gmail.com");
		//this below line is used to add HyperLink in the response
		user.add(linkTo(methodOn(UserRestController.class).getUser()).withSelfRel()); 
		return new ResponseEntity<>(user, HttpStatus.OK);
	}
}
