package StrategyPattern;

import DataModels.Order;

public class FixedDiscount implements DiscountStrategy {
    private double discount =100;

    public FixedDiscount(double discount){ //บอกว่ามันคืออันเดียวกัน ชี้
        this.discount = discount;
    }

    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice() -discount;
    }
    
}
