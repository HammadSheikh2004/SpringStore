package com.mhis.springpractice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemsDTO {
    private Integer OrderItemId;

    @NotBlank(message = "Quantity is Required!")
    private Integer orderQuantity;

    @NotBlank(message = "OrderPrice is Required!")
    private BigDecimal orderPrice;

    private Integer order_id;

    private Integer product_id;

}
