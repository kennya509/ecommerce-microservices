package org.acme;

public class Product {
    public String id;     // Було UUID, тут приймаємо як String
    public String name;
    public double price;

    // public String description; <--- ВИДАЛЯЄМО, бо його немає в product-service
}