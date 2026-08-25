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

    public void setFirstName(){
        System.out.println("Enter the First Name: ");
        String firstName = sc.next();
        boolean isValid = userRegistration.validateFirstName(firstName);
       try {
           if (isValid) {
               this.firstName = firstName;
           } else {
               throw new InvalidException("Enter valid first name");
           }
       }catch (InvalidException ie){
           ie.printStackTrace();
       }
    }

    public void setLastName(){
        System.out.println("Enter the Last Name: ");
        String lastName = sc.next();
        boolean isValid = userRegistration.validateLastName(lastName);
        System.out.println(isValid);
        try {
            if(isValid){
                this.lastName = lastName;
            }else {
                throw new InvalidException("Enter the valid Last Name");
            }
        }catch (InvalidException ie){
            ie.printStackTrace();
        }

    }

    public void setPhoneNumber() {
        System.out.println("Enter the Phone number: ");
        String phoneNumber = sc.next();
        boolean isValid = userRegistration.validateNumber(phoneNumber);
        System.out.println(isValid);
        try {
            if(isValid){
                this.phoneNumber = phoneNumber;
            }else {
                throw new InvalidException("Enter valid phone number");
            }
        }catch (InvalidException ie){
            ie.printStackTrace();
        }
    }

    public void setPassword() {
        System.out.println("Enter the Password: ");
        String password = sc.next();
        boolean isValid = userRegistration.validatePassword(password);
         try {
             System.out.println(isValid);
             if(isValid){
                 this.password = password;
             }else {
                 throw new InvalidException("Enter valid password");
             }
        }catch (InvalidException ie){
            ie.printStackTrace();
        }
    }

    public void setEmailID() {
        System.out.println("Enter the Email ID: ");
        String email = sc.next();
        boolean isValid = userRegistration.validateEmail(email);
        System.out.println(isValid);

        try {
            if(isValid){
                this.emailID = email;
            }else {
                throw new InvalidException("Enter valid email ID");
            }
        }catch (InvalidException ie){
            ie.printStackTrace();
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
