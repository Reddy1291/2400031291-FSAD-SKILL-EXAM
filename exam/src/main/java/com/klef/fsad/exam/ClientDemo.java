package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Movie m = new Movie();
        m.setId(1);
        m.setName("RRR");
        m.setDate("2022");
        m.setStatus("Released");
        m.setLanguage("Telugu");

        session.save(m);

        String hql = "update Movie set name=?1, status=?2 where id=?3";

        Query query = session.createQuery(hql);
        query.setParameter(1,"Salaar");
        query.setParameter(2,"Upcoming");
        query.setParameter(3,1);

        int result = query.executeUpdate();

        System.out.println("Rows Updated = "+result);

        tx.commit();

        session.close();
        sf.close();
    }
}