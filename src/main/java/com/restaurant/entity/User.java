package com.restaurant.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String login;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String deliveryAddress;

    public enum Role {
        CLIENT, ADMIN
    }

    public User() {}

    public User(String login, String password, Role role, String deliveryAddress) {
        this.login = login;
        this.password = password;
        this.role = role;
        this.deliveryAddress = deliveryAddress;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
}