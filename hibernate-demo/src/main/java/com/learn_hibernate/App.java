package com.learn_hibernate;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setId(1);
        s1.setName("dishika");
        s1.setTech("react");

        //save with s1 object

        Configuration config = new Configuration();
        config.addAnnotatedClass(com.learn_hibernate.Student.class);
        config.configure();  //incase for some different name apart from hibernate.cfg.xml mention that in parenthesis      

        SessionFactory factory = config.buildSessionFactory();

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

        session.persist(s1);

        transaction.commit();

    }
}
