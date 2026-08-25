package org.dreamorbit;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class  Main {
    public static void main(String[] args) {
        AlienName aName = new AlienName();
        aName.setfName("Pravven");
        aName.setmName("R");
        aName.setlName("Malavalli");

        Alien alien = new Alien();

        alien.setAid(2);
        alien.setaName(aName);
        alien.setColor("purple");


        ServiceRegistry sr = new  StandardServiceRegistryBuilder().configure().build();
        Metadata metadata = new MetadataSources(sr).getMetadataBuilder().build();
        SessionFactory sf = metadata.getSessionFactoryBuilder().build();

//        Configuration con = new Configuration().addAnnotatedClass(Alien.class);
//        ServiceRegistry ssr = new  StandardServiceRegistryBuilder().configure().build();
//        SessionFactory sf = con.buildSessionFactory(ssr);

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();


        alien = session.get(Alien.class,1 );
        System.out.println(alien);  //fetching from database

//        session.persist(alien);  //saving into database
        tx.commit();

    }
}
