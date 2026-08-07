package com.aja.bank.main.service;


import java.util.List;

import com.aja.bank.main.model.Customer;

public interface CustomerService {
	
	boolean addCustomer(Customer customer);
	
	Customer getCustomer(int customerId);
	
	List<Customer> getAllCustomers();
	
	boolean updateCustomer(Customer customer);
	
	boolean deleteCustomer(int customerId);
	
	long getCustomerCount();
	
	
	
	
	

}
