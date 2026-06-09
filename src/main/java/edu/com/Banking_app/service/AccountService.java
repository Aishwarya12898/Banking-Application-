package edu.com.Banking_app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import edu.com.Banking_app.entity.Account;
import edu.com.Banking_app.entity.User;
import edu.com.Banking_app.exception.ResourceNotFoundException;
import edu.com.Banking_app.repository.AccountRepository;
import edu.com.Banking_app.repository.UserRepository;

@Service
public class AccountService {
	
	@Autowired
	private AccountRepository accountRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public ResponseEntity<String> createAccount(Long userId,Account account){
		User u = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "userId", userId));
		
		u.addAccount(account);
		userRepository.save(u);
		return new ResponseEntity<String>("Account created",HttpStatus.CREATED);
	}
	
	public ResponseEntity<Account> getAccountById(long accountId){
		Account a = accountRepository.findById(accountId).orElseThrow(()-> new ResourceNotFoundException("Account", "AccountId", accountId));
				return new ResponseEntity<Account>(a,HttpStatus.OK);
	}
	
	public ResponseEntity<String> deleteAccountById(long userId, long accountId){
		
		User u = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "userId", userId));
		
		Account a = accountRepository.findById(accountId).orElseThrow(()-> new ResourceNotFoundException("Account", "AccountId", accountId));
		
		u.removeAccount(a);
		accountRepository.delete(a);
		return new ResponseEntity<String>("Account deleted",HttpStatus.OK);

		
	}
	
	public ResponseEntity<List<Account>> getAccountByUserId(long userId){
		List<Account> list = accountRepository.getAccountByUserId(userId);
		return new ResponseEntity<List<Account>>(list,HttpStatus.OK);
	}
	
	public ResponseEntity<Double> getBalance(long accountId){
		Account a = accountRepository.findById(accountId).orElseThrow(()-> new ResourceNotFoundException("Account", "AccountId", accountId));
		return new ResponseEntity<Double>(a.getBalance(),HttpStatus.OK);
	}

}
