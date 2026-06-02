package com.mhis.springpractice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {
    private Integer productId;

    @NotBlank(message = "Product name is required!")
    private String productName;

    @NotNull(message = "Product price is required!")
    private BigDecimal productPrice;

    @NotNull(message = "Product quantity is required!")
    private Integer productQuantity;
}
