package com.mavbites.app.model;

public class CartLine {
    private final MenuItem item;
    private int quantity;

    public CartLine(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public MenuItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = Math.max(0, quantity);
    }

    public double lineTotal() {
        return item.getPrice() * quantity;
    }
}
