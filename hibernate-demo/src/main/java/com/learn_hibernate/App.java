package com.learn_hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setId(5);
        s1.setName("dishu");
        s1.setTech("database");

        //save with s1 object

        Configuration config = new Configuration();
        config.addAnnotatedClass(com.learn_hibernate.Student.class);
        config.configure();  //incase for some different name apart from hibernate.cfg.xml mention that in parenthesis      

        SessionFactory factory = config.buildSessionFactory();

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

        // Student s1 = session.find(Student.class,1);      (eager) Fetch data and also we dont need transactions while fetching data so we can remove them
        // System.out.println(s1);
        // Student s1 = session.byId(Student.class).getReference(1);     lazy fetching -> if we do not print s1 , will not return query also, while find wil return query even if s1 is not printed

        session.persist(s1);  // to save
        // session.merge(s1);  // to update

        // Student s2 = session.find(Student.class, 4); 
        // session.remove(s2);   //to delete we need to pass object

        transaction.commit();

        session.close();
        factory.close();
    }
}
