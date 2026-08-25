package com.dreamorbit.interfacedemo;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class BankAccountDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the bank:");
        System.out.println("1)Canara Bank  2)HDFC bank");
        BankAccount bankAccount;
        int bank = sc.nextInt();
        if(bank==1){
            bankAccount = new CanaraBankAccount();
            bankOperations(bankAccount);
        }else{
            bankAccount = new HDFCBankAccount();
            bankOperations(bankAccount);
        }
    }

    private static void bankOperations(BankAccount bankAccount) {
        System.out.println("1)Deposit\n2)Withdraw\n3)Get the Balance\n4)Calculate the monthly Interest\n5)Get the Balance After Month\n6)Calculate the Future Interest\n7)exit");
        Scanner sc = new Scanner(System.in);
        boolean status = true;
        while(status){
            System.out.println("Enter the option");
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Enter the Deposit amount");
                    double amountDeposit = sc.nextDouble();
                    System.out.println(bankAccount.deposit(amountDeposit));
                    break;
                case 2:
                    System.out.println("Enter the amount to be withdrawn");
                    double amountWithdrawn = sc.nextDouble();
                    System.out.println(bankAccount.withdraw(amountWithdrawn));
                    break;
                case 3:
                    System.out.println("Your Account Balance is " + bankAccount.getBalance());
                    break;
                case 4:
                    System.out.println("Monthly Interest according to your balance is " + bankAccount.calculateMonthlyInterest());
                    break;
                case 5:
                    System.out.println("Your balance after the month will be :" + bankAccount.getBalanceAfterMonth());
                    break;
                case 6:
                    System.out.println("Enter the duration in months to be calculated");
                    System.out.println("Enter the Year");
                    int year = sc.nextInt();
                    System.out.println("Enter the month");
                    int month = sc.nextInt();
                    System.out.println("Enter the day");
                    int day = sc.nextInt();
                    LocalDate calculatingDate =LocalDate.of(year, month, day);
                    if(calculatingDate.isAfter(LocalDate.now())) {
                        System.out.println("your balance is " + bankAccount.calculateFutureInterest(calculatingDate) + " in " + calculatingDate);
                    }else{
                        System.out.println("Enter the Proper Date");
                    }
                    break;
                case 7:
                    System.out.println("Visit again");
                    status = false;
            }
        }
    }
}
