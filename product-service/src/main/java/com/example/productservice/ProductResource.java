package com.example.productservice;

import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import java.util.UUID;

@Path("/products")
public class ProductResource {

    @Inject
    ProductRepository repository;

    @GET
    @PermitAll  // <--- ЗАЛИШИЛИ ТІЛЬКИ ЦЕ. Конфлікт усунуто.
    @Produces(MediaType.APPLICATION_JSON)
    public List<Product> getAllProducts() {
        System.out.println("📩 GET /products (all) called");
        return repository.listAll();
    }

    @GET
    @Path("/{id}")
    @PermitAll // <--- Тут теж відкрили доступ, щоб не було помилок
    @Produces(MediaType.APPLICATION_JSON)
    public Product getProduct(@PathParam("id") UUID id) {
        System.out.println("📩 GET /products/" + id + " called");
        return repository.findById(id);
    }
}