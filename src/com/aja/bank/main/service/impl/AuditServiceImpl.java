package com.aja.bank.main.service.impl;

import java.time.LocalDateTime;

import com.aja.bank.main.model.AuditLog;
import com.aja.bank.main.repository.AuditRepository;
import com.aja.bank.main.service.AuditService;
import com.aja.bank.main.util.IdGeneration;

public class AuditServiceImpl implements AuditService {
	
	private final AuditRepository repository;

    public AuditServiceImpl(AuditRepository repository) {
        this.repository = repository;
    }

    @Override
    public void log(String username,
                    String role,
                    String action,
                    String remarks) {

        AuditLog audit = new AuditLog();

        audit.setAuditId(IdGeneration.generateAuditId());
        audit.setUsername(username);
        audit.setRole(role);
        audit.setAction(action);
        audit.setRemarks(remarks);
        audit.setActionTime(LocalDateTime.now());

        repository.save(audit);
    }


}
