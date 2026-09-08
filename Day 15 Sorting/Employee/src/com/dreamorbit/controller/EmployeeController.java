package com.dreamorbit.controller;

import com.dreamorbit.entity.Employee;
import com.dreamorbit.entity.EmployeeComparator;

import java.util.*;
import java.util.stream.Collectors;


public class EmployeeController {
    ArrayList<Employee> employees = new ArrayList<>();
    Employee employee;
    Scanner sc= new Scanner(System.in);

    public void addEmployee(){
        boolean isPresent = false;
        boolean isUpdating = false;
        setEmployees(isUpdating);
        for(Employee emp : employees){
            if(emp.getName().equals(employee.getName())){
                isPresent = true;
                break;
            }
        }
        if(!isPresent){
            employees.add(employee);
            employee = null;
        }else {
            System.out.println("Employee already present in database");
        }
    }
    public void displayEmployee(){
        employees.forEach(System.out::println);
    }
    public void updateEmployee(){
        boolean isUpdating = true;
        System.out.println("Enter the name of the Employee that need to be updated");
        String name = sc.next();
        boolean isPresent = false;
        for(Employee emp : employees){
            if(emp.getName().equals(name)){
                isPresent = true;
                break;
            }
        }
        if(isPresent){
            setEmployees(isUpdating);
            employee.setName(name);
            employees.replaceAll(e -> (e.getName().equals(employee.getName())) ? employee : e );
        }else {
            System.out.println("Employee Not Present in database");
        }
    }
    public void deleteEmployee(){
        System.out.println("Enter the name of the employee for deleting");
        String name = sc.next();
        boolean deleted = employees.removeIf(e -> e.getName().equals(name));
        if(!deleted)
            System.out.println("Employee not present in the database");
    }
    public void sortingUsingCompareTo(){
        Collections.sort(employees);
    }
    public void sortingUsingCompares(){
        employees.sort(new EmployeeComparator());

    }

    public void sortingUsingLambda(){
        Comparator<Employee> employeeComparator1 = (o1, o2) -> Long.compare(o1.getPhoneNumber(),o2.getPhoneNumber());
        employees.sort(employeeComparator1);
//        Comparator<Employee> empComp = (x,y) -> Long.compare(x.getPhoneNumber(),y.getPhoneNumber());

    }
    public void findEmployeeByName(){
        System.out.println("Enter the name");
        String name = sc.next();
        for(Employee emp : employees){
            if(emp.getName().equals(name)){
                System.out.println(emp);
            }

        }
    }
    public void sortingUsingStream(){
        List<Employee> employeeArrayList = employees.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(employeeArrayList);
    }

    private void setEmployees(boolean isUpdating){
        employee = new Employee();
        if(!isUpdating) {
            System.out.println("Enter the name of the Employee");
            employee.setName(sc.next());
        }
        System.out.println("Enter the email of the Employee");
        employee.setEmail(sc.next());
        System.out.println("Enter the phone number of the Employee");
        employee.setPhoneNumber(sc.nextLong());

    }

}
