package com.fsad.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.fsad.entity.Product;
import com.fsad.util.HibernateUtil;

public class ProductCRUD {

    public static void main(String[] args) {

        Session session = HibernateUtil.getFactory().openSession();

        // INSERT
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 5);
        Product p2 = new Product("Mobile", "Android Phone", 20000, 10);

        session.save(p1);
        session.save(p2);

        tx.commit();
        System.out.println("Products Inserted!");

        // READ
        Product product = session.get(Product.class, 1);
        System.out.println("Retrieved: " + product);

        // UPDATE
        Transaction tx2 = session.beginTransaction();
        product.setPrice(80000);
        product.setQuantity(4);
        session.update(product);
        tx2.commit();
        System.out.println("Product Updated!");

        // DELETE
        Transaction tx3 = session.beginTransaction();
        Product deleteProduct = session.get(Product.class, 2);
        session.delete(deleteProduct);
        tx3.commit();
        System.out.println("Product Deleted!");

        session.close();
    }
}
