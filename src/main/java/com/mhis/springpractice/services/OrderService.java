package com.mhis.springpractice.services;

import com.mhis.springpractice.dto.OrderItemsDTO;
import com.mhis.springpractice.dto.OrderReportProjection;
import com.mhis.springpractice.dto.OrdersDTO;
import com.mhis.springpractice.entities.OrderItems;
import com.mhis.springpractice.entities.Orders;
import com.mhis.springpractice.entities.Products;
import com.mhis.springpractice.repository.OrderItemsRepository;
import com.mhis.springpractice.repository.OrderRepository;
import com.mhis.springpractice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    @Autowired
    private final OrderRepository _orderRepo;
    @Autowired
    private final OrderItemsRepository _orderItemsRepo;
    @Autowired
    private final ProductRepository _productRepo;

    public OrdersDTO createOrder(OrdersDTO ordersDTO) {
        try {
            if (ordersDTO == null || ordersDTO.getOrderItemsDTOS() == null) {
                throw new RuntimeException("Invalid Orders!");
            }
            Orders orders = new Orders();
            orders.setCustomerName(ordersDTO.getCustomerName());
            orders.setCustomerEmail(ordersDTO.getCustomerEmail());
            orders.setCreatedAt(LocalDateTime.now());
            Orders savedOrder = _orderRepo.save(orders);

            for (OrderItemsDTO items : ordersDTO.getOrderItemsDTOS()) {
                Products products =
                        _productRepo.findById(items.getProduct_id())
                                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                                        "Product not found!"));

                Integer qty = items.getOrderQuantity();

                if (qty == null || qty <= 0) {
                    throw new RuntimeException("Invalid order quantity for product id: " + items.getProduct_id());
                }

                if (products.getProductQuantity() < qty) {
                    throw new RuntimeException("Insufficient stock for product: " + products.getProductName());
                }

                products.setProductQuantity(products.getProductQuantity() - qty);

                OrderItems orderItems = new OrderItems();
                orderItems.setOrderQuantity(qty);
                orderItems.setOrderPrice(items.getOrderPrice());
                orderItems.setProducts(products);
                orderItems.setOrders(savedOrder);
                _orderItemsRepo.save(orderItems);
            }
            return ordersDTO;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<OrderReportProjection> orderReportDTOS() {
        return _orderRepo.getOrderReport();
    }

}
