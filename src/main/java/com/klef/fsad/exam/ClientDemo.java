package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
  public static void main(String[] args)
  {
    Configuration cfg=new Configuration();
    cfg.configure();

    SessionFactory sf=cfg.buildSessionFactory();
    Session s=sf.openSession();

    Transaction t=s.beginTransaction();

    // INSERT
    Service ser=new Service(1,"Cleaning","2026","Pending");
    s.save(ser);

    t.commit();

    // UPDATE using HQL (named parameters)
    Transaction t2=s.beginTransaction();

    Query q=s.createQuery("update Service set name=:n,status=:s where id=:i");
    q.setParameter("n","Repair");
    q.setParameter("s","Completed");
    q.setParameter("i",1);

    q.executeUpdate();

    t2.commit();

    System.out.println("Updated successfully");

    s.close();
    sf.close();
  }
}