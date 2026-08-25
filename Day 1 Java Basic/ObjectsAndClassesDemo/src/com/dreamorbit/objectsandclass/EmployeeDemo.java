package com.dreamorbit.objectsandclass;

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee employee = new Employee();
        System.out.println("Employee States");
        System.out.println("ID: "+employee.id);
        System.out.println("Name: "+employee.name);

        System.out.println("Employee Behavior");
        employee.doWork();
        employee.haveLunch();
    }
}
