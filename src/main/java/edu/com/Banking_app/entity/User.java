package edu.com.Banking_app.entity;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long uid;
	@NotBlank(message= "name cannot be blank")
	private String name;
	@Email(message = "enter valid email")
	@Column(unique = true,nullable = false)
	private String email;
	@NotBlank(message = "password cannot be blank")
	private String password;
	
	
	//cascade means if we perform some action on parent cls ,same action happen in child cls
	@OneToMany(cascade = CascadeType.ALL ,mappedBy = "user")
	private Set<Loan> loans;   //for one use we use multiple loans for that we use set it does not allow duplicate
	
	//it is used to add the connection
	public void addLoan(Loan loan) {
		loans.add(loan);
		loan.setUser(this);
	}
	
	//it is used to remove the connection
	public void removeLoan(Loan l) {
		loans.remove(l);
		l.setUser(null);
	}
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy = "user")
	private Set<Account> accounts;
	
	public void addAccount(Account a) {
		accounts.add(a);
		a.setUser(this);
	}
	
	public void removeAccount(Account a) {
		accounts.remove(a);
		a.setUser(null);
	}
	
	public Long getUid() {
		return uid;
	}
	public void setUid(Long uid) {
		this.uid = uid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
	
	

}
