package edu.com.Banking_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.com.Banking_app.entity.Account;
import edu.com.Banking_app.service.AccountService;

@RestController
@RequestMapping("/api/Account")
public class AccountController {
	
	@Autowired
	private AccountService accountService;
	
	//create a account
	@PostMapping("/createAccount/user/{userId}")
	public ResponseEntity<String> createAccount(@PathVariable  Long userId,@RequestBody Account account){
		return accountService.createAccount(userId, account);
		
	}
	
	//get account by id
	@GetMapping("/getAccountById/{accountId}")
	public ResponseEntity<Account> getAccountById(@PathVariable long accountId){
		return accountService.getAccountById(accountId);
	}
	
	//delete account
	@DeleteMapping("/deleteAccount/User/{userId}/Account/{accountId}")
	public ResponseEntity<String> deleteAccountById(@PathVariable long userId, @PathVariable long accountId){
		return accountService.deleteAccountById(userId, accountId);
	}
	
	//get account by user id
	@GetMapping("/getAccountByUserId/{userId}")
	public ResponseEntity<List<Account>> getAccountByUserId(@PathVariable long userId){
		return accountService.getAccountByUserId(userId);
	}
	
	//get balance
	@GetMapping("/getBalance/{accountId}")
	public ResponseEntity<Double> getBalance(@PathVariable long accountId){
		return accountService.getBalance(accountId);
		
	}

}
