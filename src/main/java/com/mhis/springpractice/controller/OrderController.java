package com.mhis.springpractice.controller;

import com.mhis.springpractice.dto.OrderReportProjection;
import com.mhis.springpractice.dto.OrdersDTO;
import com.mhis.springpractice.helper.ApiResponse;
import com.mhis.springpractice.services.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService _orderService;

    public OrderController(OrderService orderService) {
        _orderService = orderService;
    }

    @PostMapping("/insertOrder")
    public ResponseEntity<ApiResponse<OrdersDTO>> insertOrder(@Valid @RequestBody OrdersDTO ordersDTO) {
        OrdersDTO result = _orderService.createOrder(ordersDTO);
        ApiResponse<OrdersDTO> response = new ApiResponse<>(true, "Order " +
                "Insert Successfully!", result);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/ordersReport")
    public ResponseEntity<ApiResponse<List<OrderReportProjection>>> ordersReport() {
        List<OrderReportProjection> result = _orderService.orderReportDTOS();
        ApiResponse<List<OrderReportProjection>> response = new ApiResponse<>(true,
                "Orders Report", result);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
