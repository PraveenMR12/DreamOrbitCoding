package org.dreamorbit;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Scanner;

public class Operation {
    private static User user;
    private static Address address;
    static Scanner sc = new Scanner(System.in);


    static void addUser(Session session, boolean fromAddress){
        user = new User();
        System.out.println("Enter ID");
        user.setUserId(sc.nextInt());
        System.out.println("Enter Name");
        user.setUserName(sc.next());
        System.out.println("Enter Number");
        user.setNumber(sc.nextLong());
        if(!fromAddress){
            System.out.println("Enter Pincode");
            int pinCode = sc.nextInt();
            address = session.get(Address.class, pinCode);
            if(address==null){
                addAddress(session, true);
            }
        }
        user.setAddress(address);
        session.persist(user);

    }
    static void getUser(Session session){
        System.out.println("Enter ID");
//        int id = sc.nextInt();
//        user = session.get(User.class, id);

//        System.out.println(user);

        Query<User> users = session.createQuery("from User",User.class);
        users.setCacheable(true);
        users.list().forEach(System.out::println);

    }
    static  void updateUser(Session session){
        System.out.println("Enter ID");
        int id = sc.nextInt();
        user = session.get(User.class, id);
        update(session);

    }

    private static void update(Session session) {

        boolean loop = true;
        while(loop) {
            System.out.println("1.Update ID\n" +
                    "2.Update Name\n" +
                    "3.Update Number\n" +
                    "4.Update Address\n" +
                    "5.Exit\n" +
                    "Enter the Option");
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Enter ID");
                    user.setUserId(sc.nextInt());
                    break;
                case 2:
                    System.out.println("Enter Name");
                    user.setUserName(sc.next());
                    break;
                case 3:
                    System.out.println("Enter Number");
                    user.setNumber(sc.nextLong());
                    break;
                case 4:
                    System.out.println("Enter Pincode");
                    int pinCode = sc.nextInt();
                    address = session.get(Address.class, pinCode);
                    if (address == null) {
                        addAddress(session, true);
                    }
                    user.setAddress(address);
                    break;
                case 5:
                    loop = false;
                    break;
                default:
                    System.out.println("Wrong input");
            }
        }
    }

    static void removeUser(Session session){
        System.out.println("Enter ID");
        int id = sc.nextInt();
        user = session.get(User.class, id);
        session.remove(user);
    }

    static void addAddress(Session session, boolean fromUser){
        address = new Address();
        System.out.println("Enter Pincode");
        address.setPinCode(sc.nextInt());
        System.out.println("Enter City");
        address.setCity(sc.next());
        System.out.println("Enter District");
        address.setDistrict(sc.next());
        System.out.println("Enter State");
        address.setState(sc.next());

        if(!fromUser) {
            System.out.println("Enter Id of user");
            int id = sc.nextInt();
            user = session.get(User.class, id);
            if (user == null) {
                addUser(session,true);
            }
        }
        address.getUsers().add(user);
        session.persist(address);

    }
    static void getAddress(Session session){
//        System.out.println("Enter Pincode");
//        int pincode = sc.nextInt();
//        address = session.get(Address.class, pincode);
//
//        System.out.println(user);

        Query<Address> address = session.createQuery("from Address",Address.class);
        address.setCacheable(true);
        address.list().forEach(System.out::println);
    }
    static  void updateAddress(Session session){
        System.out.println("Enter Pincode");
        int pincode = sc.nextInt();
        address = session.get(Address.class, pincode);
        updateA(session);

    }

    private static void updateA(Session session) {

        boolean loop = true;
        while(loop) {
            System.out.println("1.Update Pincode\n" +
                    "2.Update City\n" +
                    "3.Update District\n" +
                    "4.Update State\n" +
                    "5.Add User\n" +
                    "6.Exit\n" +
                    "Enter the Option");
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Enter Pincode");
                    address.setPinCode(sc.nextInt());
                    break;
                case 2:
                    System.out.println("Enter City");
                    address.setCity(sc.next());
                    break;
                case 3:
                    System.out.println("Enter District");
                    address.setDistrict(sc.next());
                    break;
                case 4:
                    System.out.println("Enter State");
                    address.setState(sc.next());
                    break;
                case 5:
                    System.out.println("Enter Id of user");
                    int id = sc.nextInt();
                    user = session.get(User.class, id);
                    if (user == null) {
                        addUser(session, true);
                    }
                    address.getUsers().add(user);
                    break;
                case 6:
                    loop = false;
                    break;
                default:
                    System.out.println("Wrong input");
            }
        }
    }

    static void removeAddress(Session session){
        System.out.println("Enter Pincode");
        int pincode = sc.nextInt();
        address = session.get(Address.class, pincode);
        session.remove(address);
    }
}
