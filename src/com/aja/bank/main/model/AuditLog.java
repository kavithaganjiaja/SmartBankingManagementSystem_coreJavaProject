package com.aja.bank.main.model;

import java.time.LocalDateTime;

public class AuditLog {
	
	private long auditId;
    private String username;
    private String role;
    private String action;
    private LocalDateTime actionTime;
    private String remarks;

    public AuditLog() {
    }

	public long getAuditId() {
		return auditId;
	}

	public void setAuditId(long auditId) {
		this.auditId = auditId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public LocalDateTime getActionTime() {
		return actionTime;
	}

	public void setActionTime(LocalDateTime actionTime) {
		this.actionTime = actionTime;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public AuditLog(long auditId, String username, String role, String action, LocalDateTime actionTime,
			String remarks) {
		super();
		this.auditId = auditId;
		this.username = username;
		this.role = role;
		this.action = action;
		this.actionTime = actionTime;
		this.remarks = remarks;
	}


}
