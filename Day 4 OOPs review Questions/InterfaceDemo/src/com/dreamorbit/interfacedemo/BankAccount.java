package com.dreamorbit.interfacedemo;


import java.time.LocalDate;

public interface BankAccount {
    String deposit(double amount);
    String withdraw(double amount);
    double getBalance();
    double calculateMonthlyInterest();
    double getBalanceAfterMonth();
    double calculateFutureInterest(LocalDate calDate);

}
