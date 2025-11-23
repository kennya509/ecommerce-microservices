package com.example.orderservice;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.UUID;

@RegisterRestClient(configKey = "user-client")
public interface UserClient {
    @GET
    @Path("/users/{id}")
    GetUserResponse getUser(@PathParam("id") UUID id);
}