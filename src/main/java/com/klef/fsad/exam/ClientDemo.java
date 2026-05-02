package com.klef.fsad.exam;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction t = session.beginTransaction();

        // Inserting a record
        Invoice inv = new Invoice();
        inv.setId(101);
        inv.setName("Sarvani Raavi");
        inv.setDate("2026-05-02");
        inv.setStatus("Paid");

        session.save(inv);
        t.commit();
        System.out.println("Record Inserted Successfully!");
        
        // Viewing all records using HQL
        Query q = session.createQuery("from Invoice");
        List<Invoice> list = q.list();
        for (Invoice i : list) {
            System.out.println("ID: " + i.getId() + " Name: " + i.getName());
        }

        session.close();
        sf.close();
    }
}