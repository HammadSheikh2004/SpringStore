package com.mhis.springpractice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdersDTO {
    private Integer orderId;

    @NotBlank(message = "Name is required!")
    private String customerName;

    @NotBlank(message = "Email is required!")
    private String customerEmail;

    private LocalDateTime createdAt;

    List<OrderItemsDTO> orderItemsDTOS = new ArrayList<>() {
    };
}
