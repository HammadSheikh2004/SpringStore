package com.mhis.springpractice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderItems {
    @Column(name = "order_items_id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer OrderItemId;

    @Column(name = "order_quantity", nullable = false)
    @NotBlank(message = "Quantity is Required!")
    private Integer OrderQuantity;

    @Column(name = "order_price", nullable = false)
    @NotBlank(message = "OrderPrice is Required!")
    private BigDecimal OrderPrice;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Orders orders;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Products products;

}
