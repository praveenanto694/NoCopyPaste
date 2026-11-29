package com.nocopypaste;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Main {

    private static final Map<String, Order> ordersList = new HashMap<>();

    public static void main(String[] args){

        BigDecimal combinedValue = BigDecimal.ZERO;

        processOrder("ORD001", "John", "Laptop", 2, new BigDecimal("45000.50"));
        processOrder("ORD002", "David", "Keyboard", -3, new BigDecimal("1500.75"));
        processOrder("ORD003", "Peter", "Mouse", 5, new BigDecimal("41000.00"));
        processOrder("ORD001", "James", "Monitor", 2, new BigDecimal("25000.00"));

        System.out.println("--- Order Summary ---");
        for(Map.Entry<String, Order> entry : ordersList.entrySet()){
            BigDecimal orderTotal = entry.getValue().calculateTotalAmount();
            System.out.println(entry.getValue().getOrderId() +" : " + orderTotal);
            combinedValue = combinedValue.add(orderTotal);
        }

        System.out.println("Successful orders : "+ordersList.size());
        System.out.println("Combined total : "+combinedValue);

        System.out.println("--- Search Results ---");
        searchOrder("ORD003");
        searchOrder("ORD005");
    }

    private static void processOrder(String orderNum, String customerName, String productName, int quantity, BigDecimal price) {

        try{
            Order order = new Order(orderNum, customerName, productName, quantity, price);
                if (ordersList.containsKey(order.getOrderId())) {
                    throw new IllegalArgumentException("Order ID already exists");
                }
                ordersList.put(order.getOrderId(), order);
                System.out.println("Order "+order.getOrderId() +" successfully processed");
        }
        catch(IllegalArgumentException e){
            System.out.println("The order number : "+ orderNum +" failed because : " + e.getMessage());
        }
    }

    private static void searchOrder(String orderId){
        System.out.println("Searching for "+ orderId);
        Order orderSearch = ordersList.get(orderId);
        if(orderSearch != null)
        {
            System.out.println("\nCustomer: " + orderSearch.getCustomerName() +
                    "\nProduct: "+ orderSearch.getProductName()+
                    "\nQuantity: "+orderSearch.getQuantity()+
                    "\nTotal amount: "+orderSearch.calculateTotalAmount());
        }
        else{
            System.out.println("Order not found");
        }
    }
}
