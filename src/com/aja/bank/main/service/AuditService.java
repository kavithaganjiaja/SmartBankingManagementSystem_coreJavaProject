package com.aja.bank.main.service;

public interface AuditService {
	
	void log(String username,
            String role,
            String action,
            String remarks);


}
