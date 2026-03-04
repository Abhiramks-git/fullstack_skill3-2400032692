package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        // INSERT
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Gaming Laptop", 80000, 5);
        Product p2 = new Product("Keyboard", "Mechanical Keyboard", 2500, 20);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        // RETRIEVE
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Product product = session2.get(Product.class, 1);
        System.out.println("Retrieved: " + product.getName());

        // UPDATE
        Transaction tx2 = session2.beginTransaction();
        product.setPrice(75000);
        product.setQuantity(4);
        session2.update(product);
        tx2.commit();

        // DELETE
        Transaction tx3 = session2.beginTransaction();
        Product deleteProduct = session2.get(Product.class, 2);
        session2.delete(deleteProduct);
        tx3.commit();

        session2.close();
        HibernateUtil.getSessionFactory().close();
    }
}