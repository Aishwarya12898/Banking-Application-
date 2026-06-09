package edu.com.Banking_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.com.Banking_app.entity.Loan;
import edu.com.Banking_app.service.LoanService;

@RestController
@RequestMapping("/api/Loan")
public class LoanController {
	
	@Autowired
	
	private LoanService loanService;
	
	//apply for a loan
	@PostMapping("/apply/{userId}")
	public String applyLoan(@PathVariable long userId,@RequestBody Loan loan) {
		return loanService.applyLoan(userId,loan);
	}
	
	//get loan by id
	@GetMapping("/getLoanById/{id}")
	public Loan getLoanById(@PathVariable long id) {
		return loanService.getLoanById(id);
	}
	
	//delete a loan
	@DeleteMapping("/delete/User/{userId}/Loan/{loanId}")
	public String deleteLoan(@PathVariable long userId, @PathVariable long loanId) {
		return loanService.deleteLoan(userId, loanId);
	}
	
	//get loan by user
	@GetMapping("/getLoanByUserId/{userId}")
	public List<Loan> getLoanByUserId(@PathVariable long userId){
		return loanService.getLoanByUserId(userId);
	}
	
	//get loan status
	@GetMapping("/getLoanStatus/{id}")
	public String getLoanStatus(@PathVariable long id) {
		return loanService.getLoanStatus(id);
	}
	

}
