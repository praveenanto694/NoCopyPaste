package com.nocopypaste.repository;

import com.nocopypaste.model.Order;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryOrderRepository implements OrderRepository {

    private final Map<String, Order> ordersMap = new HashMap<>();

    @Override
    public Order storingOrder(Order order) {
        ordersMap.put(order.getOrderId(), order);
        return order;
    }

    @Override
    public boolean isOrderExists(String orderId) {
        return ordersMap.containsKey(orderId);
    }

    @Override
    public Order retrieveOrder(String orderId) {
        return ordersMap.get(orderId);
    }

    @Override
    public List<Order> retrieveAllOrder() {
        return  new ArrayList<>(ordersMap.values());
    }

    @Override
    public int countOrders() {
        return ordersMap.size();
    }
}
