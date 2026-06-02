package com.mhis.springpractice.dto;

import java.math.BigDecimal;

public interface OrderReportProjection {

    Integer getProductId();

    String getProductName();

    String getCustomerName();

    String getCustomerEmail();

    Integer getOrderQuantity();

    BigDecimal getProductPrice();

    BigDecimal getTotalPrice();
}

