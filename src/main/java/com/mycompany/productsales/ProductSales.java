/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.productsales;

/**
 *
 * @author RC_Student_Lab
 */
public class ProductSales implements IProduct {

    // NOTE: I have used AI to help guide me in writing this code.
    // I have understood the logic and rewritten it in my own style.

    // Method to calculate the total of all sales
    @Override
    public int TotalSales(int[][] salesData) {
        int total = 0;

        // Loop through each year of sales
        for (int[] yearSales : salesData) {
            // Loop through each product/quarter sale
            for (int sale : yearSales) {
                total += sale; // add to total
            }
        }

        return total; // return final total
    }

    // Method to calculate the average sales
    @Override
    public double AverageSales(int[][] salesData) {
        int total = TotalSales(salesData); // reuse total calculation
        int count = 0;

        // Count how many sales entries there are
        for (int[] yearSales : salesData) {
            count += yearSales.length;
        }

        // Return average (rounding can be handled in unit test)
        return total / (double) count;
    }

    // Method to find the biggest sale
    @Override
    public int MaxSale(int[][] salesData) {
        int max = salesData[0][0]; // start with first value

        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                if (sale > max) {
                    max = sale; // update if bigger
                }
            }
        }

        return max;
    }

    // Method to find the smallest sale
    @Override
    public int MinSale(int[][] salesData) {
        int min = salesData[0][0]; // start with first value

        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                if (sale < min) {
                    min = sale; // update if smaller
                }
            }
        }

        return min;
    }
}
