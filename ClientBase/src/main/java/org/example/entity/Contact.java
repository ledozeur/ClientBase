package org.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "contacts")
public class Contact {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$")
    @Column(name = "phone", nullable = false)
    private String phone;
    
    @NotBlank
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    
    @OneToOne
    private Client client;
    

    public Contact() {}
    
    public Contact(String phone, String email) {
        this.phone = phone;
        this.email = email;
    }

    public Contact(long l, String s, String mail) {
    }

    public Contact(Long o, String s, String mail) {
    }


    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public Client getClient() {
        return client;
    }
    
    public void setClient(Client client) {
        this.client = client;
    }

    @Override
    public String toString() {
        return "Контакты клиента: " +
                "id=" + id +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'';
    }
} 