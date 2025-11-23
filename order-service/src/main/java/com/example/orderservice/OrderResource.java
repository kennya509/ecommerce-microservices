package com.example.orderservice;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.UUID;

@Path("/orders")
public class OrderResource {
    @Inject
    OrderRepository repository;

    @Inject
    @RestClient
    UserClient userClient;

    @Inject
    @RestClient
    ProductClient productClient;

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response createOrder(OrderRequest request) {
        // Перевірка вхідних даних
        if (request.getQuantity() <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Quantity must be positive")
                    .build();
        }

        GetUserResponse user = userClient.getUser(request.getUserId());
        if (user == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("User not found")
                    .build();
        }

        // Перевірка продукту
        GetProductResponse product = productClient.getProduct(request.getProductId());
        if (product == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Product not found")
                    .build();
        }

        // Створення замовлення
        Order order = new Order(request.getUserId(), request.getProductId(), request.getQuantity());
        repository.save(order);
        return Response.ok(order).build();
    }
}

class OrderRequest {
    private UUID userId;
    private UUID productId;
    private int quantity;

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}