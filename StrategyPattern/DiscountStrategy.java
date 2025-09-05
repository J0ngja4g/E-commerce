package StrategyPattern;


import DataModels.Order;

interface DiscountStrategy {
    public double applyDiscount(Order order);
}
