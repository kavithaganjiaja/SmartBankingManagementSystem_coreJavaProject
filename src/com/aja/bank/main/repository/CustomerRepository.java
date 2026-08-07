package com.aja.bank.main.repository;

import java.util.List;
import com.aja.bank.main.model.Customer;

public interface CustomerRepository {
	
	boolean save(Customer customer);
	Customer findById(long customerId);
	List<Customer> findAll();
	boolean update(Customer customer);
	boolean delete(long customerId);
	boolean existsById(long customerId);
	Customer findByUsername(String username);
	boolean existsByUsername(String username);
	long count();
	
	

}
