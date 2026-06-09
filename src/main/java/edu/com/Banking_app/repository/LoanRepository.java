package edu.com.Banking_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.com.Banking_app.entity.Loan;
import edu.com.Banking_app.entity.User;

public interface LoanRepository extends JpaRepository<Loan, Long> {
	
	List<Loan> findByUserUid(long uid);

}
