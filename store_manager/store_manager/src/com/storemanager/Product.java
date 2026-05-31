package com.storemanager;

/**
 * Lop Product — mo hinh du lieu san pham.
 * Chi chua du lieu va cach hien thi, khong chua logic xu ly.
 */
public class Product {

    private final String name;
    private final double price;

    // ── Constructor ──────────────────────────────────────────────
    public Product(String name, double price) {
        this.name  = name;
        this.price = price;
    }

    // ── Getters ──────────────────────────────────────────────────
    public String getName()  { return name; }
    public double getPrice() { return price; }

    // ── toString ─────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format("  %-25s : %,.0f d", name, price);
    }
}
