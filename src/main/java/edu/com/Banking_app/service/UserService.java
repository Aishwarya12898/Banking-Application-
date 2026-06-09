package edu.com.Banking_app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.com.Banking_app.entity.User;
import edu.com.Banking_app.exception.ResourceNotFoundException;
import edu.com.Banking_app.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public User fetchById(long id) {
		return userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User","Id",id));
	}
	
	public User saveUser(User u) {
		return userRepository.save(u);
	}
	
	public String deleteUserById(long id) {
		User u = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User","Id",id));
		
		userRepository.deleteById(id);
		
		return "Data deleted";
	}
	
	public List<User> searchUserByName(String name){
		return userRepository.findByName(name);
	}

	

}
