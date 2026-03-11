package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
   public static void main(String[] args)
   {
      Configuration cfg = new Configuration();
      cfg.configure("hibernate.cfg.xml");

      SessionFactory sf = cfg.buildSessionFactory();
      Session session = sf.openSession();

      Transaction tx = session.beginTransaction();

      Service s = new Service();
      s.setId(1);
      s.setName("Website Development");
      s.setDate(new Date());
      s.setStatus("Pending");
      s.setDescription("Creating a company website");

      session.save(s);

      tx.commit();

      System.out.println("Record Inserted Successfully");

      session.beginTransaction();

      String hql = "update Service set name=:name, status=:status where id=:id";

      Query query = session.createQuery(hql);

      query.setParameter("name", "Mobile App Development");
      query.setParameter("status", "Completed");
      query.setParameter("id", 1);

      int result = query.executeUpdate();

      session.getTransaction().commit();

      System.out.println("Number of rows updated: " + result);

      session.close();
      sf.close();
   }
}