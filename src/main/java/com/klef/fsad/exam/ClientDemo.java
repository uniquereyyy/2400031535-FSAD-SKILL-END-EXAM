package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();

        // INSERT OPERATION
        Session session1 = sf.openSession();
        Transaction tx1 = session1.beginTransaction();

        CustomerAccount c = new CustomerAccount("Sai", "Test Account", new Date(), "Active");
        session1.save(c);

        tx1.commit();
        session1.close();

        // UPDATE OPERATION
        Session session2 = sf.openSession();
        Transaction tx2 = session2.beginTransaction();

        CustomerAccount obj = session2.get(CustomerAccount.class, 1);
        obj.name = "Updated Name";
        obj.status = "Inactive";

        session2.update(obj);

        tx2.commit();
        session2.close();

        sf.close();
    }
}