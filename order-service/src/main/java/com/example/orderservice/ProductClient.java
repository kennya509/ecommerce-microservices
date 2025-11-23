package com.example.orderservice;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.UUID;

@RegisterRestClient(configKey = "product-client")
public interface ProductClient {
    @GET
    @Path("/products/{id}")
    GetProductResponse getProduct(@PathParam("id") UUID id);
}