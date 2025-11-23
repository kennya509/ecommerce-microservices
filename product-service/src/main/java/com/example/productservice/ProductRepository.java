package com.example.productservice;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.List;       // <-- ДОБАВЛЕНО
import java.util.ArrayList;  // <-- ДОБАВЛЕНО

@ApplicationScoped
public class ProductRepository {

    private final Map<UUID, Product> products = new HashMap<>();

    public ProductRepository() {
        // Создаём продукты с рандомными UUID
        Product laptop = new Product("Laptop", 1000.0);
        Product phone = new Product("Phone", 500.0);

        // Ключ карты = UUID продукта
        products.put(laptop.getId(), laptop);
        products.put(phone.getId(), phone);

        // Выводим ID продуктов в консоль
        System.out.println("✅ Repository initialized with random product IDs:");
        System.out.println("   Laptop ID: " + laptop.getId());
        System.out.println("   Phone  ID: " + phone.getId());
    }

    public Product findById(UUID id) {
        Product product = products.get(id);
        if (product != null) {
            System.out.println("🔍 Product found: " + product.getName() + " (ID: " + product.getId() + ")");
        } else {
            System.out.println("❌ Product not found for ID: " + id);
        }
        return product;
    }

    public void save(Product product) {
        products.put(product.getId(), product);
        System.out.println("💾 Saved product: " + product.getName() + " (ID: " + product.getId() + ")");
    }

    // --- ВОТ НОВЫЙ МЕТОД, КОТОРЫЙ МЫ ДОБАВИЛИ ---
    /**
     * Возвращает список всех продуктов из Map.
     * @return List<Product>
     */
    public List<Product> listAll() {
        System.out.println("🔍 Returning all " + products.values().size() + " products.");
        // products.values() - это коллекция всех Продуктов
        // Мы просто конвертируем ее в новый ArrayList
        return new ArrayList<>(products.values());
    }
    // --- КОНЕЦ НОВОГО МЕТОДА ---
}