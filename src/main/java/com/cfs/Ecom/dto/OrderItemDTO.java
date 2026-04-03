package com.cfs.Ecom.dto;

public class OrderItemDTO {

    private String productName;

    private double productPrice;

    private int quatity;

    public OrderItemDTO(String productName, double productPrice, int quatity) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.quatity = quatity;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getQuatity() {
        return quatity;
    }

    public void setQuatity(int quatity) {
        this.quatity = quatity;
    }
}
