package com.atm.exception;

public  class NegativeAmountException extends Exception {

    private static final long serialVersionUID = 1L;

    public NegativeAmountException() {

    }
    public NegativeAmountException(String msg) {
        super(msg);
    }
}
