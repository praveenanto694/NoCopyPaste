package com.nocopypaste;

import com.nocopypaste.model.Order;
import com.nocopypaste.repository.InMemoryOrderRepository;
import com.nocopypaste.repository.OrderRepository;
import com.nocopypaste.service.OrderService;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args){

        OrderRepository repository = new InMemoryOrderRepository();

        OrderService orderService = new OrderService(repository);

        processOrder(orderService,"ORD001", "John", "Laptop", 2, new BigDecimal("45000.50"));
        processOrder(orderService,"ORD002", "David", "Keyboard", -3, new BigDecimal("1500.75"));
        processOrder(orderService,"ORD003", "Peter", "Mouse", 5, new BigDecimal("41000.00"));
        processOrder(orderService,"ORD001", "James", "Monitor", 2, new BigDecimal("25000.00"));

        printOrderSummary(orderService);

        displaySearchResult("ORD003",orderService.searchOrder("ORD003"));
        displaySearchResult("ORD005",orderService.searchOrder("ORD005"));

        }

    private static void processOrder(OrderService orderService, String order, String name, String product, int quantity, BigDecimal price){

        try{
            Order orderResult = orderService.processOrder(order, name, product, quantity, price);
            System.out.println("Order "+orderResult.getOrderId() +" successfully processed");
        }
        catch(IllegalArgumentException e){
            System.out.println("The order number : "+ order +" failed because : " + e.getMessage());
        }
    }

    private static void displaySearchResult(String orderId, Order searchResult)
    {
        if(searchResult == null){
            System.out.println("Order "+orderId +" not found");
        }
        else
        {
            System.out.println("Search Result for Order : "+orderId +" \nCustomer : "+searchResult.getCustomerName()
                    +"\nProduct : "+searchResult.getProductName()
                    +"\nQuantity : "+searchResult.getQuantity()
                    +"\nTotal Amount : "+searchResult.calculateTotalAmount());
        }
    }

    private static void printOrderSummary(OrderService orderService){
        System.out.println("--- Order Summary ---");
        for(Order orders : orderService.getAllOrders()){
            System.out.println(orders.getOrderId() +" : " + orders.calculateTotalAmount());
        }

        System.out.println("Successful orders : "+orderService.getOrderCount());
        System.out.println("Combined total : "+orderService.getCombinedTotal());

    }
}