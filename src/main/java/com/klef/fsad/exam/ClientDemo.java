package com.klef.fsad.exam;

import java.util.List;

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
cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

Transport t = new Transport();

t.setId(101);
t.setName("Bus");
t.setDate("12-03-2026");
t.setStatus("Active");
t.setType("Public");

session.save(t);

tx.commit();

System.out.println("Record Inserted Successfully");

// HQL Query

Session session2 = sf.openSession();

Query q = session2.createQuery("from Transport");

List<Transport> list = q.getResultList();

for(Transport tr : list)
{
System.out.println(
tr.getId()+" "+
tr.getName()+" "+
tr.getDate()+" "+
tr.getStatus()+" "+
tr.getType()
);
}

session2.close();
sf.close();

}

}