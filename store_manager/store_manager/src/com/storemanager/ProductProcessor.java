package com.storemanager;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Interface ProductProcessor
 *
 * Gom 3 loai method theo yeu cau:
 *   - abstract : bat buoc lop con override
 *   - static   : tien ich chung, goi qua ten interface
 *   - default  : co san implementation, lop con co the override neu can
 */
public interface ProductProcessor {

    // ================================================================
    //  ABSTRACT METHOD — lop con PHAI cai dat
    //  Tinh tong gia tri cua toan bo danh sach san pham
    // ================================================================
    double calculateTotalValue(List<Product> products);


    // ================================================================
    //  STATIC METHOD — goi truc tiep: ProductProcessor.printProductList(...)
    //  In toan bo danh sach san pham ra console
    // ================================================================
    static void printProductList(List<Product> products) {
        System.out.println("  +" + "-".repeat(42) + "+");
        System.out.printf("  | %-25s | %12s |%n", "Ten san pham", "Gia (d)");
        System.out.println("  +" + "-".repeat(42) + "+");

        // Dung for-each de in tung san pham
        for (Product p : products) {
            System.out.printf("  | %-25s | %,12.0f |%n", p.getName(), p.getPrice());
        }

        System.out.println("  +" + "-".repeat(42) + "+");
        System.out.println("  Tong so san pham: " + products.size());
    }


    // ================================================================
    //  DEFAULT METHOD — co san implementation, lop con co the ghi de
    //  Kiem tra co san pham nao co gia > 100 khong
    //  Su dung Predicate<Product> de dinh nghia dieu kien loc
    // ================================================================
    default boolean hasExpensiveProduct(List<Product> products) {
        // Dinh nghia Predicate: san pham co gia > 100
        Predicate<Product> isExpensive = product -> product.getPrice() > 100;

        // Dung stream + anyMatch ket hop Predicate de kiem tra
        return products.stream().anyMatch(isExpensive);
    }


    // ================================================================
    //  DEFAULT METHOD (bo sung) — loc va tra ve danh sach san pham dat
    //  Dung Predicate<Product> tuong tu hasExpensiveProduct
    // ================================================================
    default List<Product> getExpensiveProducts(List<Product> products) {
        Predicate<Product> isExpensive = product -> product.getPrice() > 100;

        // Dung stream + filter + collect de lay danh sach
        return products.stream()
                       .filter(isExpensive)
                       .collect(Collectors.toList());
    }
}
