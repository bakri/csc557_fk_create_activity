package com.example.retrieve_create_demo;

import java.time.LocalDateTime;

public class User {

    private int id;
    private String email;
    private String username;
    private String password;
    private String token;
    private String lease; // Using LocalDateTime for the timestamp string
    private String role;
    private int isActive; // Kept as Integer to match the 1/0 in your JSON

    private String secret;

    // Default Constructor (Required for JSON deserialization)
    public User() {
    }

    // All-args Constructor
    public User(int id, String email, String username, String password, String token,
                String lease, String role, int isActive, String secret) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.password = password;
        this.token = token;
        this.lease = lease;
        this.role = role;
        this.isActive = isActive;
        this.secret = secret;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getLease() {
        return lease;
    }

    public void setLease(String lease) {
        this.lease = lease;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getIsActive() {
        return isActive;
    }

    public void setIsActive(Integer isActive) {
        this.isActive = isActive;
    }

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    // toString method for easy debugging
    @Override
    public String toString() {
        return username + " (" + id + ")";
    }
}
