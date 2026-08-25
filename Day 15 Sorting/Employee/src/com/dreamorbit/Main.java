package com.dreamorbit;

import com.dreamorbit.controller.EmployeeController;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Employee Book");
        Scanner sc = new Scanner(System.in);

        EmployeeController controller = new EmployeeController();
        boolean operation = true;
        while (operation) {
            System.out.println("Select the Operation:\n" +
                    "(i) Add Employee\n" +
                    "(ii) Get Employee By name\n" +
                    "(iii) Get all Employee\n" +
                    "(iv) Edit Employee\n" +
                    "(v) Delete Employee\n" +
                    "(vi) Sorting Using CompareTo\n" +
                    "(vii) Sorting Using compares\n" +
                    "(viii) Sorting Using Lambda\n" +
                    "(iX) Sorting Using Stream\n" +
                    "(x) exit");
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    controller.addEmployee();
                    break;

                case 2:

                    controller.findEmployeeByName();
                    break;

                case 3:
                    controller.displayEmployee();
                    break;

                case 4:
                    controller.updateEmployee();
                    break;

                case 5:
                    controller.deleteEmployee();
                    break;

                case 6:
                    controller.sortingUsingCompareTo();
                    break;

                case 7:
                    controller.sortingUsingCompares();
                    break;

                case 8:
                    controller.sortingUsingLambda();
                    break;

                case 9:
                    controller.sortingUsingStream();
                    break;

                case 10:
                    operation = false;
                    break;


                default:
                    System.out.println("Invalid input");
            }

        }
    }
}
