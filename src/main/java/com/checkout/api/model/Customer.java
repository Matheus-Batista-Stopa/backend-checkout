package com.checkout.api.model;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class Customer {

    private final long id;
    private String name;
    private String phone;
    private String email;
    private final OffsetDateTime registrationDate;
    private boolean active = true;

    public Customer(long id, String name, String phone, String email) {
        this.id = id;
        setName(name);
        setPhone(phone);
        setEmail(email);
        this.registrationDate = OffsetDateTime.now(ZoneOffset.UTC);
    }

    public Customer(Customer customer) {
        this.id = customer.id;
        this.name = customer.name;
        this.phone = customer.phone;
        this.email = customer.email;
        this.registrationDate = customer.registrationDate;
        this.active = customer.active;
    }

    public void update(String name, String phone, String email) {
        setName(name);
        setPhone(phone);
        setEmail(email);
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public OffsetDateTime getRegistrationDate() { return registrationDate; }
    public boolean isActive() { return active; }

    private void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Nome não pode ser vazio");

        this.name = name.strip().replaceAll("\\s+", " ");
    }

    private void setPhone(String phone) {
        if (phone == null || phone.isBlank()) throw new IllegalArgumentException("Telefone não pode ser vazio");

        String normalizedPhone = phone.replaceAll("\\D", "");

        if (!normalizedPhone.matches("[1-9]{2}9\\d{8}")) { throw new IllegalArgumentException("Telefone celular inválido"); }

        this.phone = normalizedPhone;
    }

    private void setEmail(String email) {
        if (email == null || email.isBlank()) throw new IllegalArgumentException("Email não pode ser vazio");

        String normalizedEmail = email.strip().toLowerCase();

        if (!normalizedEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) { throw new IllegalArgumentException("E-mail inválido"); }

        this.email = normalizedEmail;
    }

    public void deactivate() { this.active = false; }
    public void activate() { this.active = true; }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", registration date=" + registrationDate.atZoneSameInstant(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS xxx")) +
                ", active=" + active +
                '}';
    }

}
