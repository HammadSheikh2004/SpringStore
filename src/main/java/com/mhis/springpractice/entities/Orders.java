package com.mhis.springpractice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Integer OrderId;

    @Column(name = "customer_name", nullable = false)
    @NotBlank(message = "Name is required!")
    private String customerName;

    @Column(name = "customer_email", nullable = false, unique = true)
    @NotBlank(message = "Email is required!")
    @Email(message = "Please enter a valid email address!")
    private String customerEmail;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "orders")
    private List<OrderItems> orderItems;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

}
