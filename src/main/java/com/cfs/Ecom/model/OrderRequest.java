package com.cfs.Ecom.model;

import java.util.Map;

public class OrderRequest {

    private Map<Long,Integer> productionQuantities;
    private double totalAmount;

    public Map<Long, Integer> getProductQuantities() {
        return productionQuantities;
    }

    public void setProductionQuantities(Map<Long, Integer> productionQuantities) {
        this.productionQuantities = productionQuantities;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
