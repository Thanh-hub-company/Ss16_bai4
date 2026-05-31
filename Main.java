package com.storemanager;

import java.util.Arrays;
import java.util.List;

/**
 * Chuong trinh chinh — demo toan bo chuc nang
 *
 * Thu tu thuc hien:
 *   1. Tao danh sach san pham
 *   2. Kiem tra co san pham dat > 100 khong
 *   3. Tinh tong gia tri san pham
 *   4. In toan bo danh sach bang static method
 */
public class Main {

    public static void main(String[] args) {

        // ── 1. TAO DANH SACH SAN PHAM ────────────────────────────
        List<Product> products = Arrays.asList(
            new Product("But bi Thien Long",      5_000),
            new Product("Banh mi pate",           15_000),
            new Product("Ca phe sua da",          35_000),
            new Product("Sach Lap Trinh Java",    120_000),
            new Product("Tai nghe Sony WH",    1_200_000),
            new Product("Ban phim co Keychron",  900_000),
            new Product("Laptop Dell XPS 15", 28_000_000)
        );

        // Tao doi tuong xu ly (su dung interface lam kieu bien — polymorphism)
        ProductProcessor processor = new ProductProcessorImpl();

        printTitle("QUAN LY SAN PHAM CUA HANG");

        // ── 2. KIEM TRA SAN PHAM DAT (default method + Predicate) ─
        printSection("KIEM TRA SAN PHAM CO GIA > 100 d");

        if (processor.hasExpensiveProduct(products)) {
            // Co san pham dat — in ra danh sach cac san pham do
            System.out.println("  => Co san pham dat tien (gia > 100 d):");
            System.out.println();

            // Dung default method getExpensiveProducts de lay danh sach
            List<Product> expensiveList = processor.getExpensiveProducts(products);

            // Dung for-each de in tung san pham dat
            for (Product p : expensiveList) {
                System.out.println("     * " + p);
            }
        } else {
            System.out.println("  => Khong co san pham dat tien.");
        }

        // ── 3. TINH TONG GIA TRI (abstract method) ───────────────
        printSection("TONG GIA TRI SAN PHAM");

        double total = processor.calculateTotalValue(products);
        System.out.printf("  => Tong gia tri: %,.0f d%n", total);

        // ── 4. IN TOAN BO DANH SACH (static method) ──────────────
        printSection("DANH SACH SAN PHAM");

        // Goi static method qua ten interface — khong can doi tuong
        ProductProcessor.printProductList(products);

        System.out.println();
    }

    // ── Tien ich in giao dien ────────────────────────────────────
    private static void printTitle(String title) {
        String line = "=".repeat(50);
        System.out.println("\n  " + line);
        System.out.printf("  | %-48s |%n", title);
        System.out.println("  " + line);
    }

    private static void printSection(String title) {
        System.out.println("\n  >> " + title);
        System.out.println("  " + "-".repeat(44));
    }
}
