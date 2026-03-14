package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
                Session session = HibernateUtil.getSessionFactory().openSession();

                Transaction tx = session.beginTransaction();

                // Insert using Persistent Object

                Shipment s1 = new Shipment(
                        "Electronics Shipment",
                        new Date(),
                        "Dispatched",
                        "Hyderabad",
                        "Delhi"
                );

                session.save(s1);

                System.out.println("Shipment Inserted Successfully");

                tx.commit();

                // Delete using HQL with Named Parameter

                Transaction tx2 = session.beginTransaction();

                String hql = "delete from Shipment where id = :sid";

                Query query = session.createQuery(hql);

                query.setParameter("sid", 1);

                int result = query.executeUpdate();

                System.out.println("Deleted Records = " + result);

                tx2.commit();

                session.close();
            }
    }
