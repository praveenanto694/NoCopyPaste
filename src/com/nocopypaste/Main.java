package com.nocopypaste;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args){

        OrderService orderService = new OrderService();

        orderService.processOrder("ORD001", "John", "Laptop", 2, new BigDecimal("45000.50"));
        orderService.processOrder("ORD002", "David", "Keyboard", -3, new BigDecimal("1500.75"));
        orderService.processOrder("ORD003", "Peter", "Mouse", 5, new BigDecimal("41000.00"));
        orderService.processOrder("ORD001", "James", "Monitor", 2, new BigDecimal("25000.00"));

        orderService.printOrderSummary();
        orderService.printOrderSummary();

        orderService.searchOrder("ORD003");
        orderService.searchOrder("ORD005");


    }
}
