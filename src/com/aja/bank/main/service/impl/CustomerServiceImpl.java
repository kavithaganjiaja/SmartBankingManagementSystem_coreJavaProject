package com.aja.bank.main.service.impl;


import java.util.List;

import com.aja.bank.main.exception.CustomerNotFoundException;
import com.aja.bank.main.exception.DuplicateCustomerException;
import com.aja.bank.main.model.Customer;
import com.aja.bank.main.repository.CustomerRepository;
import com.aja.bank.main.service.AuditService;
import com.aja.bank.main.service.CustomerService;
import com.aja.bank.main.thread.AuditExecutor;
import com.aja.bank.main.thread.AuditTask;
import com.aja.bank.main.util.CustomerValidator;

public class CustomerServiceImpl implements CustomerService {
	
	private final CustomerRepository customerRepository;
	private final AuditService auditService;
	
	public CustomerServiceImpl(CustomerRepository customerRepository,AuditService auditService) {
		this.customerRepository = customerRepository;
		this.auditService=auditService;
	}
	

	@Override
	public boolean addCustomer(Customer customer) {
		
		CustomerValidator.validateCustomer(customer);
		
		if (customerRepository.existsById(customer.getCustomerId())) {

			throw new DuplicateCustomerException("Customer ID " + customer.getCustomerId() + " already exists.");

		}	
		if (customerRepository.existsByUsername(customer.getUsername())) {
	        throw new DuplicateCustomerException(
	                "Username '" + customer.getUsername() + "' already exists.");
	    }
		boolean saved =  customerRepository.save(customer);
		
		if (saved) {
			AuditExecutor.execute(

				    new AuditTask(auditService,
	                "admin",
	                "ADMIN",
	                "CREATE_CUSTOMER",
	                "Created Customer ID " + customer.getCustomerId())
				    );
	    }

	    return saved;

	}

	@Override
	public Customer getCustomer(int customerId) {
		validateCustomerExists(customerId);

		return customerRepository.findById(customerId);

	}

	@Override
	public List<Customer> getAllCustomers() {

		return customerRepository.findAll();

	}

	@Override
	public boolean updateCustomer(Customer customer) {
		CustomerValidator.validateCustomer(customer);
		validateCustomerExists(customer.getCustomerId());
		return customerRepository.update(customer);
	}

	@Override
	public boolean deleteCustomer(int customerId) {

		validateCustomerExists(customerId);
		return customerRepository.delete(customerId);

	}

	private void validateCustomerExists(long l) {

		if (!customerRepository.existsById(l)) {
			throw new CustomerNotFoundException("Customer with ID " + l + " was not found.");
		}
		
		
	}


	@Override
	public long getCustomerCount() {
	    return customerRepository.count();

	}


	
	
	

	
}
