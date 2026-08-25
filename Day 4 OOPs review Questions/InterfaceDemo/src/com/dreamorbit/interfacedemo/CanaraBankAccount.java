package com.dreamorbit.interfacedemo;


import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class CanaraBankAccount implements BankAccount{

    LocalDate presentDate = LocalDate.now();

    private double balance =0;
    private final double rateOfInterest = 12;
    @Override
    public String deposit(double amount) {
            balance += amount;
            return amount+" added successfully to Your Canara Bank Account";

    }

    @Override
    public String withdraw(double amount) {
        if(balance>=amount){
            balance -= amount;
            return amount+"rs successfully debited from Your Canara Bank Account";
        }else{
            return "Your Canara Bank Account balance is low";
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public double calculateMonthlyInterest() {

        return balance*rateOfInterest/100;
    }

    @Override
    public double getBalanceAfterMonth() {
        balance +=balance*rateOfInterest/100;
        return balance;
    }

    @Override
    public double calculateFutureInterest(LocalDate calDate) {
        int months =(int) ChronoUnit.MONTHS.between(presentDate,calDate);
        int days =(int) ChronoUnit.DAYS.between(presentDate,calDate);
        int remainingDays = days - (int) ChronoUnit.DAYS.between(presentDate, presentDate.plusMonths(months));
        System.out.println(remainingDays);
        System.out.println(months);
        double totalInterestMoney = 0;
        for (int i = 0; i < months; i++) {
            totalInterestMoney +=balance*rateOfInterest/100;
            balance +=balance*rateOfInterest/100;

        }
        for(int i = 0; i < days; i++){
            balance += balance * rateOfInterest / (100 * 30);
        }

        System.out.println(totalInterestMoney);
        return balance;
    }
}
