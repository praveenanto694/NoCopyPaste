package com.nocopypaste.model;

import java.math.BigDecimal;

public class Order {
    private final String orderId;
    private String customerName;
    private String productName;
    private int quantity;
    private BigDecimal pricePerUnit;

    public Order(String orderNum, String customerName, String productName, int quantity, BigDecimal price)
    {

        if(orderNum == null || orderNum.isBlank()){
            throw new IllegalArgumentException("Order Id should not be blank");
        }
        if(customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("Customer Name should not be blank");
        }
        if(productName == null || productName.isBlank()){
            throw new IllegalArgumentException("Product Name should not be blank");
        }
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity should not be zero or less");
        }
        if(price == null  || price.signum() <= 0){
            throw new IllegalArgumentException("Price should not br blank or less than zero");
        }

        this.orderId = orderNum;
        this.customerName = customerName;
        this.productName = productName;
        this.quantity = quantity;
        this.pricePerUnit = price;

    }

    public String getOrderId()
    {
        return orderId;
    }
    public String getCustomerName()
    {
        return customerName;
    }
    public String getProductName()
    {
        return productName;
    }
    public int getQuantity()
    {
        return quantity;
    }
    public BigDecimal getPricePerUnit()
    {
        return pricePerUnit;
    }


    public BigDecimal calculateTotalAmount()
    {
        return new BigDecimal(this.quantity).multiply(this.pricePerUnit);
    }

}
