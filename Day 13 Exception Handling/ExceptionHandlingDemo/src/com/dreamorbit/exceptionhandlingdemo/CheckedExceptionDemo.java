package com.dreamorbit.exceptionhandlingdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

class  CheckedExceptionDemo {


    public static void main(String[] args) {
        Connection con;
        PreparedStatement preparedStatement;
     try{
         Class.forName("com.mysql.cj.jdbc.driver");
         con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db", "root", "root");
         preparedStatement = con.prepareStatement("Insert into customer values(1, 'Praveen', 23 )");
         int isInserted = preparedStatement.executeUpdate();
         if(isInserted==1){
             System.out.println("Successfully updated");
         }else{
             System.out.println("Unsuccessful");
         }
     }catch(SQLException sqlException){
         System.out.println("Problem while loading SQL");
     }catch (ClassNotFoundException classNotFoundException){
         System.out.println("Problem while loading Class");
     }catch (Exception e){
         e.printStackTrace();
     }
    }
}
