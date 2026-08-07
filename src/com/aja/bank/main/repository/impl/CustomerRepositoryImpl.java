package com.aja.bank.main.repository.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.aja.bank.main.model.Customer;
import com.aja.bank.main.repository.CustomerRepository;

public class CustomerRepositoryImpl implements CustomerRepository {
	private final Map<Long, Customer> customers = new HashMap<>();
	
	@Override
	public boolean save(Customer customer) {

		customers.put(customer.getCustomerId(), customer);
		return true;

	}

	@Override
	public Customer findById(long customerId) {

		return customers.get(customerId);

	}

	@Override
	public List<Customer> findAll() {
		return new ArrayList<>(customers.values());

	}

	@Override
	public boolean update(Customer customer) {
		if (!existsById(customer.getCustomerId())) {
			return false;
		}
		customers.put(customer.getCustomerId(), customer);
		return true;

	}

	@Override
	public boolean delete(long customerId) {
		if (!existsById(customerId)) {
			return false;
		}
		return customers.remove(customerId) != null;
	}

	@Override
	public boolean existsById(long customerId) {

		return customers.containsKey(customerId);
	}
	@Override
	public Customer findByUsername(String username) {
		
		for(Customer customer : customers.values()){

	        if(customer.getUsername().equalsIgnoreCase(username)){
	            return customer;
	        }

	    }

	    return null;

	}
	@Override
	public boolean existsByUsername(String username) {
		
		for (Customer customer : customers.values()) {

	        if (customer.getUsername().equalsIgnoreCase(username)) {
	            return true;
	        }
	    }

	    return false;
	}

	@Override
	public long count() {
		return customers.size();

	}

	
}
