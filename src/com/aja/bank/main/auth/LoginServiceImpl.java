package com.aja.bank.main.auth;

import java.time.LocalDate;

import com.aja.bank.main.enums.UserRole;
import com.aja.bank.main.model.Customer;
import com.aja.bank.main.model.User;
import com.aja.bank.main.repository.CustomerRepository;
import com.aja.bank.main.service.AuditService;

public class LoginServiceImpl implements LoginService {
	
	private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    private final CustomerRepository customerRepository;
    private final AuditService auditService;
    

    public LoginServiceImpl(CustomerRepository customerRepository,AuditService auditService) {
        this.customerRepository = customerRepository;
        this.auditService=auditService;
    }


	@Override
	public boolean adminLogin(String username, String password) {
		
		if (ADMIN_USERNAME.equals(username)
                && ADMIN_PASSWORD.equals(password)) {

            User admin = new User(username, password, UserRole.ADMIN);

            Session.login(admin,null);

            return true;
        }

        return false;
	}

	@Override
	public boolean customerLogin(String username, String password) {
		
		Customer customer = customerRepository.findByUsername(username);

	    if (customer == null) {
	        return false;
	    }

	    if (!customer.getPassword().equals(password)) {
	        return false;
	    }

	    User user = new User(
	            customer.getUsername(),
	            null,
	            UserRole.CUSTOMER);

	    Session.login(user,customer);

	    return true;

	}

	@Override
	public boolean forgotPassword(int customerId, String panNumber, LocalDate dob, String newPassword) {

	    Customer customer =
	            customerRepository.findById(customerId);

	    if(customer == null) {
	        throw new RuntimeException(
	                "Customer not found.");
	    }

	    if(!customer.getPanNumber()
	            .equalsIgnoreCase(panNumber)) {

	        throw new IllegalArgumentException(
	                "Invalid PAN Number.");
	    }

	    if(!customer.getDateOfBirth()
	            .equals(dob)) {

	        throw new IllegalArgumentException(
	                "Date of Birth does not match.");
	    }

	    customer.setPassword(newPassword);

	    customerRepository.update(customer);

	    return true;
	}
	
	@Override
	public boolean changePassword(int customerId, String oldPassword, String newPassword) {
		

		Customer customer = customerRepository.findById(customerId);

		
		if(customer == null) {
	        throw new RuntimeException("Customer not found.");
	    }

	    if(!customer.getPassword().equals(oldPassword)) {
	        throw new IllegalArgumentException(
	                "Old password is incorrect.");
	    }

	    customer.setPassword(newPassword);

	    boolean updated = customerRepository.update(customer);

	    if (updated) {
	        auditService.log(
	                customer.getUsername(),
	                "CUSTOMER",
	                "CHANGE_PASSWORD",
	                "Password changed successfully.");
	    }

	    return updated;


	}
}
