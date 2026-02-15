package com.vendor.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Sale {
    private final Drink drink;
    private final LocalDateTime timestamp;
    private final double profit;

    public Sale(Drink drink, double profit) {
        this.drink = drink;
        this.timestamp = LocalDateTime.now();
        this.profit = profit;
    }

    public Drink getDrink() {
        return drink;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public double getProfit() {
        return profit;
    }

    public double getRevenue() {
        return drink.getPrice();
    }

    public boolean isToday() {
        LocalDateTime now = LocalDateTime.now();
        return timestamp.toLocalDate().equals(now.toLocalDate());
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("[%s] %s | Revenue: $%.2f | Profit: $%.2f",
            timestamp.format(formatter), drink, getRevenue(), profit);
    }
}
