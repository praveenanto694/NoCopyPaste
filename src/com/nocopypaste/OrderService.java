package com.nocopypaste;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class OrderService {

    private final Map<String, Order> ordersMap = new HashMap<>();

    public void processOrder(String orderNum, String customerName, String productName, int quantity, BigDecimal price) {

        try{
            Order order = new Order(orderNum, customerName, productName, quantity, price);
            if (this.ordersMap.containsKey(order.getOrderId())) {
                throw new IllegalArgumentException("Order ID already exists");
            }
            this.ordersMap.put(order.getOrderId(), order);
            System.out.println("Order "+order.getOrderId() +" successfully processed");
        }
        catch(IllegalArgumentException e){
            System.out.println("The order number : "+ orderNum +" failed because : " + e.getMessage());
        }
    }

    public void searchOrder(String orderId){
        System.out.println("Searching for "+ orderId);
        Order orderSearch = this.ordersMap.get(orderId);
        if(orderSearch != null)
        {
            System.out.println("\nCustomer: " + orderSearch.getCustomerName() +
                    "\nProduct: "+ orderSearch.getProductName()+
                    "\nQuantity: "+orderSearch.getQuantity()+
                    "\nTotal amount: "+orderSearch.calculateTotalAmount()+"\n");
        }
        else{
            System.out.println("Order not found");
        }
    }

    public void printOrderSummary(){
        BigDecimal combinedValue = BigDecimal.ZERO;
        System.out.println("--- Order Summary ---");
        for(Map.Entry<String, Order> entry : this.ordersMap.entrySet()){
            BigDecimal orderTotal = entry.getValue().calculateTotalAmount();
            System.out.println(entry.getValue().getOrderId() +" : " + orderTotal);
            combinedValue = combinedValue.add(orderTotal);
        }

        System.out.println("Successful orders : "+this.ordersMap.size());
        System.out.println("Combined total : "+combinedValue);
    }
}
