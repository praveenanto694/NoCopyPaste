package com.nocopypaste.service;

import com.nocopypaste.model.Order;
import com.nocopypaste.repository.OrderRepository;

import java.math.BigDecimal;
import java.util.List;

public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository)
    {
        this.repository = repository;
    }

    public Order processOrder(String orderNum, String customerName, String productName, int quantity, BigDecimal price) {

       Order orderProcessResult = new Order(orderNum, customerName, productName, quantity, price);
       if(repository.isOrderExists(orderNum)){
           throw new IllegalArgumentException("Order ID Already exists");
       }
        return repository.storingOrder(orderProcessResult);
    }

    public Order searchOrder(String orderId){
        return repository.retrieveOrder(orderId);
    }

    public List<Order> getAllOrders(){
        return  repository.retrieveAllOrder();
    }

    public int getOrderCount(){
        return repository.countOrders();
    }

    public BigDecimal getCombinedTotal(){
        BigDecimal combinedValue = BigDecimal.ZERO;
        List<Order> allOrders = repository.retrieveAllOrder();
        for(Order order : allOrders){
            combinedValue = combinedValue.add(order.calculateTotalAmount());
        }
        return combinedValue;
    }
}
