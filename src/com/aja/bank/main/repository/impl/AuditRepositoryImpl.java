package com.aja.bank.main.repository.impl;

import java.util.ArrayList;
import java.util.List;

import com.aja.bank.main.model.AuditLog;
import com.aja.bank.main.repository.AuditRepository;

public class AuditRepositoryImpl implements AuditRepository {

	private final List<AuditLog> auditLogs = new ArrayList<>();

	@Override
	public boolean save(AuditLog auditLog) {
		return auditLogs.add(auditLog);
	}

	@Override
	public List<AuditLog> findAll() {
		return new ArrayList<>(auditLogs);
	}

}
