package com.aja.bank.main.enums;

public enum Branch {

    HYDERABAD("SBIH0001001"),
    BANGALORE("SBIB0001002"),
    CHENNAI("SBIC0001003"),
    VIJAYAWADA("SBIV0001004");

    private final String ifscCode;

    Branch(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getIfscCode() {
        return ifscCode;
    }
}
