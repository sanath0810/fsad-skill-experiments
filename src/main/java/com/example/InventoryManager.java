package com.example;

import jakarta.persistence.*;

import java.util.List;

public class InventoryManager {

    private EntityManagerFactory emf;
    private EntityManager em;

    public InventoryManager() {
        emf = Persistence.createEntityManagerFactory("retail-inventory-pu");
        em = emf.createEntityManager();
    }

    // Create (Insert)
    public void addProduct(Product product) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(product);
        tx.commit();
        System.out.println("Product added: " + product);
    }

    // Read (Retrieve by ID)
    public Product getProductById(Long id) {
        return em.find(Product.class, id);
    }

    // Read (Retrieve all)
    public List<Product> getAllProducts() {
        TypedQuery<Product> query = em.createQuery("SELECT p FROM Product p", Product.class);
        return query.getResultList();
    }

    // Update
    public void updateProduct(Long id, Double newPrice, Integer newQuantity) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Product product = em.find(Product.class, id);
        if (product != null) {
            if (newPrice != null) product.setPrice(newPrice);
            if (newQuantity != null) product.setQuantity(newQuantity);
            em.merge(product);
            System.out.println("Product updated: " + product);
        } else {
            System.out.println("Product not found with id: " + id);
        }
        tx.commit();
    }

    // Delete
    public void deleteProduct(Long id) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Product product = em.find(Product.class, id);
        if (product != null) {
            em.remove(product);
            System.out.println("Product deleted: " + product);
        } else {
            System.out.println("Product not found with id: " + id);
        }
        tx.commit();
    }

    public void close() {
        em.close();
        emf.close();
    }

    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();

        // Insert multiple products
        Product p1 = new Product("Laptop", "High-performance laptop", 1200.00, 10);
        Product p2 = new Product("Mouse", "Wireless mouse", 25.00, 50);
        Product p3 = new Product("Keyboard", "Mechanical keyboard", 80.00, 30);

        manager.addProduct(p1);
        manager.addProduct(p2);
        manager.addProduct(p3);

        // Retrieve a product
        Product retrieved = manager.getProductById(1L);
        System.out.println("Retrieved product: " + retrieved);

        // Update price and quantity
        manager.updateProduct(1L, 1100.00, 8);

        // Delete a product
        manager.deleteProduct(2L);

        // List all products
        List<Product> products = manager.getAllProducts();
        System.out.println("All products:");
        for (Product p : products) {
            System.out.println(p);
        }

        manager.close();
    }
}