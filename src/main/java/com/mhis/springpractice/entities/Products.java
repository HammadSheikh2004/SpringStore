package com.mhis.springpractice.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Integer ProductId;

    @Column(name = "product_name", nullable = false)
    @NotBlank(message = "Product name is required!")
    private String ProductName;

    @Column(name = "product_price", nullable = false)
    @NotBlank(message = "Product price is required!")
    private BigDecimal ProductPrice;

    @Column(name = "product_quantity", nullable = false)
    @NotBlank(message = "Product Quantity is required!")
    private Integer ProductQuantity;

    @JsonIgnore
    @OneToMany(mappedBy = "products")
    private List<OrderItems> orderItems;
}
