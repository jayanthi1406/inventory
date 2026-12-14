
package com.example.inventory_management;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AppTest {

    private InventoryService service;

    // Initialize inventory before every test
    @BeforeEach
    void setUp() {

        service = new InventoryService();

        service.addProduct(
            new Product("P101", "Laptop",
                new BigDecimal("50000.00"), 10)
        );

        service.addProduct(
            new Product("P102", "Mouse",
                new BigDecimal("500.00"), 5)
        );
    }

    // Test 1: Add product
    @Test
    void testAddProduct() {

        assertEquals(
            "Laptop",
            service.getProduct("P101").getName()
        );
    }

    // Test 2: Prevent duplicate products
    @Test
    void testDuplicateProduct() {

        assertThrows(
            IllegalArgumentException.class,
            () -> service.addProduct(
                new Product("P101", "Duplicate",
                    new BigDecimal("100.00"), 2)
            )
        );
    }

    // Test 3: Update stock
    @Test
    void testUpdateStock() {

        service.updateStock("P101", 15);

        assertEquals(
            15,
            service.getProduct("P101").getQuantity()
        );
    }

    // Test 4: Sell product
    @Test
    void testSellProduct() {

        service.sellProduct("P101", 3);

        assertEquals(
            7,
            service.getProduct("P101").getQuantity()
        );
    }

    // Test 5: Prevent selling more than available stock
    @Test
    void testInsufficientStock() {

        assertThrows(
            IllegalStateException.class,
            () -> service.sellProduct("P102", 10)
        );
    }

    // Test 6: Find low-stock products
    @Test
    void testLowStockProducts() {

        assertEquals(
            1,
            service.getLowStockProducts(5).size()
        );
    }

    // Test 7: Calculate total inventory value
    @Test
    void testTotalInventoryValue() {

        assertEquals(
            new BigDecimal("502500.00"),
            service.calculateTotalInventoryValue()
        );
    }
}
