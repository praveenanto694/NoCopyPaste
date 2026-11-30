package com.nocopypaste;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {

    private final Map<String, Order> ordersMap = new HashMap<>();

    public Order processOrder(String orderNum, String customerName, String productName, int quantity, BigDecimal price) {

       Order orderProcessResult = new Order(orderNum, customerName, productName, quantity, price);
       if(ordersMap.containsKey(orderProcessResult.getOrderId()))       {
           throw new IllegalArgumentException("Order ID Already exists");
       }
           ordersMap.put(orderNum, orderProcessResult);
           return orderProcessResult;
    }

    public Order searchOrder(String orderId){
        return this.ordersMap.get(orderId);
    }

    public List<Order> getAllOrders(){
        return  new ArrayList<>(ordersMap.values());
    }

    public int getOrderCount(){
        return ordersMap.size();
    }

    public BigDecimal getCombinedTotal(){
        BigDecimal combinedValue = BigDecimal.ZERO;
        for(Order order : ordersMap.values()){
            combinedValue = combinedValue.add(order.calculateTotalAmount());
        }
        return combinedValue;
    }
}
