package org.dreamorbit;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;

public class Main {
    public static void main(String[] args) {

        Laptop laptop = new Laptop();
        laptop.setlId(1);
        laptop.setlName("acer");
        laptop.setlPrice(50);

        Student student = new Student();
        student.setsId(1);
        student.setsName("Pooja");
        student.setMarks(100);
        student.getLaptops().add(laptop);

        laptop.getStudent().add(student);

        ServiceRegistry sr = new StandardServiceRegistryBuilder().configure().build();
        Metadata meta = new MetadataSources(sr).getMetadataBuilder().build();
        SessionFactory sf = meta.getSessionFactoryBuilder().build();

        Session session1 = sf.openSession();
        Transaction trn = session1.beginTransaction();

        session1.persist(laptop);
        session1.persist(student);

        trn.commit();
        session1.close();


    }
}