package com.nocopypaste.repository;

import com.nocopypaste.model.Order;

import java.util.List;

public interface OrderRepository {

    Order storingOrder(Order order);
    boolean isOrderExists(String orderId);
    Order retrieveOrder(String orderId);
    List<Order> retrieveAllOrder();
    int countOrders();
}