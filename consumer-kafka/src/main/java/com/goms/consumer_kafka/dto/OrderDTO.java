package com.goms.consumer_kafka.dto;

public class OrderDTO {

    private String orderId;
    private String product;
    private Double price;

    public OrderDTO() {
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getProductToString() {
        return "orderId='" + this.orderId + '\''
                + ", product='" + this.product + '\''
                + ", price=" + this.price
                + '}';
    }
}
