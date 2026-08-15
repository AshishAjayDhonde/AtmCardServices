package com.atm.model;

import com.atm.exception.InsufficientFundsException;
import com.atm.exception.NegativeAmountException;

public interface BankAccount {
    void deposit(double amt) throws NegativeAmountException;
    void withdraw(double amt) throws NegativeAmountException, InsufficientFundsException;
    void currentBalance();
}
