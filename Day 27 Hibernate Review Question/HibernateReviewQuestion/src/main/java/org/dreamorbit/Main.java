package org.dreamorbit;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

        Session session1 = sessionFactory.openSession();
        Transaction tran = session1.beginTransaction();

        callMethods(session1);

        tran.commit();
        session1.close();
    }

    private static void callMethods(Session session){
        Scanner sc = new Scanner(System.in);

        boolean loop = true;
        while(loop) {
            System.out.println("1.Add User\n" +
                    "2.Get User\n" +
                    "3.Update User\n" +
                    "4.Delete User\n" +
                    "5.Add Address\n" +
                    "6.Get Address\n" +
                    "7.Update Address\n" +
                    "8.Delete Address\n" +
                    "9.Exit\n" +
                    "Enter the Option");
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    Operation.addUser(session, false);
                    break;
                case 2:
                    Operation.getUser(session);
                    break;
                case 3:
                    Operation.updateUser(session);
                    break;
                case 4:
                    Operation.removeUser(session);
                    break;
                case 5:
                    Operation.addAddress(session, false);
                    break;
                case 6:
                    Operation.getAddress(session);
                    break;
                case 7:
                    Operation.updateAddress(session);
                    break;
                case 8:
                    Operation.removeAddress(session);
                    break;
                case 9:
                    loop = false;
                    break;
                default:
                    System.out.println("Wrong input");
            }
        }
    }
}