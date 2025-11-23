package com.example.orderservice;

import java.util.UUID;

public class GetUserResponse {
    private UUID id;
    private String name;
    private String email;

    public GetUserResponse(String name, String email) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.email = email;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}

