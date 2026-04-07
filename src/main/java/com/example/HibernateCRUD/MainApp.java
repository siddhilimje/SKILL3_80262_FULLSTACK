package com.example.HibernateCRUD;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 75000, 10));
        session.save(new Product("Mobile", "Electronics", 20000, 25));
        session.save(new Product("Keyboard", "Accessories", 1500, 50));
        session.save(new Product("Mouse", "Accessories", 800, 100));
        session.save(new Product("Monitor", "Electronics", 12000, 15));
        session.save(new Product("Chair", "Furniture", 5000, 5));

        tx.commit();

        session.createQuery("FROM Product ORDER BY price ASC", Product.class).list();
        session.createQuery("FROM Product ORDER BY price DESC", Product.class).list();
        session.createQuery("FROM Product ORDER BY quantity DESC", Product.class).list();

        Query<Product> page1 = session.createQuery("FROM Product", Product.class);
        page1.setFirstResult(0);
        page1.setMaxResults(3);

        Query<Product> page2 = session.createQuery("FROM Product", Product.class);
        page2.setFirstResult(3);
        page2.setMaxResults(3);

        session.createQuery("SELECT COUNT(p) FROM Product p", Long.class).uniqueResult();
        session.createQuery("SELECT COUNT(p) FROM Product p WHERE quantity > 0", Long.class).uniqueResult();
        session.createQuery("SELECT MIN(price), MAX(price) FROM Product", Object[].class).uniqueResult();

        session.createQuery("SELECT description, COUNT(*) FROM Product GROUP BY description", Object[].class).list();
        session.createQuery("FROM Product WHERE price BETWEEN 1000 AND 20000", Product.class).list();

        session.createQuery("FROM Product WHERE name LIKE 'M%'", Product.class).list();
        session.createQuery("FROM Product WHERE name LIKE '%e'", Product.class).list();
        session.createQuery("FROM Product WHERE name LIKE '%top%'", Product.class).list();
        session.createQuery("FROM Product WHERE LENGTH(name) = 5", Product.class).list();

        session.close();
        System.out.println("HQL Operations Executed Successfully");
    }
}
