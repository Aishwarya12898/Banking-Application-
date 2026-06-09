package edu.com.Banking_app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.com.Banking_app.entity.Loan;
import edu.com.Banking_app.entity.User;
import edu.com.Banking_app.exception.ResourceNotFoundException;
import edu.com.Banking_app.repository.LoanRepository;
import edu.com.Banking_app.repository.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class LoanService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private LoanRepository loanRepository;
	
	@Transactional
	public String applyLoan(long userId,Loan loan) {
		User u = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User"," User Id =",userId));
			u.addLoan(loan);
			userRepository.save(u);
			
			return "Loan applied";
			
		}
	public Loan getLoanById(Long id) {
		return loanRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Loan"," Loan Id ",id));
		
	}
	
	public String deleteLoan(Long userId,Long loanId) {
		User u = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User"," User Id =",userId));
		
		Loan l = loanRepository.findById(loanId).orElseThrow(()-> new ResourceNotFoundException("Loan"," Loan Id ",loanId));
		
		u.removeLoan(l);
		loanRepository.delete(l);
		return "Loan Deleted";
	}
	
	public List<Loan> getLoanByUserId(long userId){
		return loanRepository.findByUserUid(userId);
	}
	
	public String getLoanStatus(long id) {
		Loan l = loanRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Loan"," Loan Id ",id));
		
		return l.getStatus();
	}
	
	

}
