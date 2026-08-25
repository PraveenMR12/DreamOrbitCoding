package org.dreamorbit;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.NativeQuery;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.transform.Transformers;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {


        ServiceRegistry reg = new StandardServiceRegistryBuilder().configure().build();
        Metadata meta = new MetadataSources(reg).getMetadataBuilder().build();
        SessionFactory sf = meta.getSessionFactoryBuilder().build();

        Session session1 = sf.openSession();
        Transaction trans = session1.beginTransaction();

        //Inserting 50 entries into table
//        Random random = new Random();
//        for(int i = 1; i <= 50; i++)
//        {
//            Student student = new Student();
//            student.setId(i);
//            student.setName("Student "+i);
//            student.setMarks(random.nextInt(100));
//            session1.persist(student);
//        }

        //fetching all the student from the table or using condition
//        Query<Student> q = session1.createQuery("from Student where marks > 35");
//        List<Student> list = q.list();
//        list.forEach(System.out::println);


        //fetching particular Student using query
//        int b = 80;
//        Query<Student> q = session1.createQuery("from Student where marks = :b", Student.class);
//        q.setParameter("b", b);
//        Student s = q.uniqueResult();
//        System.out.println(s);

        //Using SQL in Hibernate using NativeQuery
        int id = 55;
        NativeQuery<Object[]> query = session1.createNativeQuery("select name, marks from StudentTable where marks >  :id", Object[].class);
        query.setParameter("id", id);
        List<Map<String, Object>> s = query.getResultStream()
                .map(objectStream->{
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("name", objectStream[0]);
                    map.put("marks", objectStream[1]);
                    return map;
                }).collect(Collectors.toList());

        for (Map<String, Object> o : s) {
            System.out.println("Name : "+ o.get("name")+ ", Marks : "+ o.get("marks"));

        }

        trans.commit();
        session1.close();

    }
}