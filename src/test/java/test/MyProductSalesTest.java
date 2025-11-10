/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package test;

import com.mycompany.productsales.ProductSales;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MyProductSalesTest {

    private ProductSales mySalesCalc;
    private int[][] myData;
    // NOTE: I used AI to guide me, but I understood and rewrote the code myself.
    // Initialize objects and sample data before each test


    // Check that total sales calculation works
    @Test
    void testTotalSales() {
        int expectedTotal = 300 + 150 + 700 + 250 + 200 + 600; // 2200
        int actualTotal = mySalesCalc.TotalSales(myData);

        assertEquals(expectedTotal, actualTotal, "Total sales should match the sum of all values");
    }

    // Check that average sales is calculated correctly and rounded
    @Test
    void testAverageSales() {
        int expectedAverage = 367; // rounded average
        int actualAverage = (int) mySalesCalc.AverageSales(myData);

        assertEquals(expectedAverage, actualAverage, "Average sales should be rounded to 367");
    }

    // Check that maximum sale is identified correctly
    @Test
    void testMaxSale() {
        int expectedMax = 700;
        int actualMax = mySalesCalc.MaxSale(myData);

        assertEquals(expectedMax, actualMax, "Max sale should be 700");
    }

    // Check that minimum sale is identified correctly
    @Test
    void testMinSale() {
        int expectedMin = 150;
        int actualMin = mySalesCalc.MinSale(myData);

        assertEquals(expectedMin, actualMin, "Min sale should be 150");
    }
}
