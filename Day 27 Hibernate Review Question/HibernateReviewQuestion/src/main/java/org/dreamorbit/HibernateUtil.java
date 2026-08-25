package org.dreamorbit;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {
    private static SessionFactory sessionFactory;

    static SessionFactory getSessionFactory(){
        if(sessionFactory==null){

            //Creating Registry
            ServiceRegistry registry = new StandardServiceRegistryBuilder().configure().build();

            //Creating Metadata
            Metadata meta = new MetadataSources(registry).getMetadataBuilder().build();

            //Creating SessionFactory
            sessionFactory = meta.getSessionFactoryBuilder().build();
        }

        return sessionFactory;
    }
}
