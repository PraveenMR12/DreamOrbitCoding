package com.dreamorbit.userdetails;

import com.dreamorbit.user_reg.UserRegistration;

import java.util.Scanner;

public class UserDetails {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String password;
    private String emailID;
    Scanner sc = new Scanner(System.in);
    UserRegistration userRegistration = new UserRegistration();

    public void setFirstName() {
        System.out.println("Enter the First Name: ");
        String firstName = sc.next();
        boolean isValid = userRegistration.validateFirstName(firstName);
        if(isValid){
            this.firstName = firstName;
        }else {
            System.out.println("Enter valid first name");
        }
    }

    public void setLastName() {
        System.out.println("Enter the Last Name: ");
        String lastName = sc.next();
        boolean isValid = userRegistration.validateLastName(lastName);
        System.out.println(isValid);
        if(isValid){
            this.lastName = lastName;
        }else {
            System.out.println("Enter valid last name");
        }

    }

    public void setPhoneNumber() {
        System.out.println("Enter the Phone number: ");
        String phoneNumber = sc.next();
        boolean isValid = userRegistration.validateNumber(phoneNumber);
        System.out.println(isValid);
        if(isValid){
            this.phoneNumber = phoneNumber;
        }else {
            System.out.println("Enter valid phone number");
        }
    }

    public void setPassword() {
        System.out.println("Enter the Password: ");
        String password = sc.next();
        boolean isValid = userRegistration.validatePassword(password);
        System.out.println(isValid);
        if(isValid){
            this.password = password;
        }else {
            System.out.println("Enter valid password");
        }
    }

    public void setEmailID() {
        System.out.println("Enter the Email ID: ");
        String email = sc.next();
        boolean isValid = userRegistration.validateEmail(email);
        System.out.println(isValid);
        if(isValid){
            this.emailID = email;
        }else {
            System.out.println("Enter valid email ID");
        }
    }

    @Override
    public String toString() {
        return "UserDetails{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", password='" + password + '\'' +
                ", emailID='" + emailID + '\'' +
                ", sc=" + sc +
                ", userRegistration=" + userRegistration +
                '}';
    }
}
