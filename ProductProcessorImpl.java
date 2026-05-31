package com.storemanager;

import java.util.List;

/**
 * Lop ProductProcessorImpl — implements ProductProcessor
 *
 * Nhiem vu chinh: cai dat phuong thuc abstract calculateTotalValue().
 * Cac phuong thuc static va default da co san tu interface,
 * nen lop nay chi can override nhung gi muon thay doi.
 */
public class ProductProcessorImpl implements ProductProcessor {

    // ================================================================
    //  OVERRIDE abstract method
    //  Tinh tong gia tri = tong gia cua toan bo san pham
    //  Su dung stream() + mapToDouble() + sum()
    // ================================================================
    @Override
    public double calculateTotalValue(List<Product> products) {
        // stream() → mapToDouble lay gia tung san pham → sum() tinh tong
        return products.stream()
                       .mapToDouble(Product::getPrice)
                       .sum();
    }

    // ================================================================
    //  Co the override default method neu muon tuy chinh
    //  Vi du: thay nguong > 100 thanh > 500_000
    //  Trong bai nay giu nguyen default tu interface
    // ================================================================
}
