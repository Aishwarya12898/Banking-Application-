package edu.com.Banking_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.com.Banking_app.entity.User;
import edu.com.Banking_app.service.UserService;

@RestController
@RequestMapping("/api/User")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	//get user by id
	@GetMapping("/{id}")
	public User fetchById(@PathVariable long id) {
		return userService.fetchById(id);
	}
	
	//create new user
	@PostMapping("/save")
	public User saveUser(@RequestBody User u) {
		return userService.saveUser(u);
		
	}
	
	//delete user by name
	@DeleteMapping("/search")
	public List<User> searchUser(@RequestParam String name){
		return userService.searchUserByName(name);
	}
	
	
	

}
