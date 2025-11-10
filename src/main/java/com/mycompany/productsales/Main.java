/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.productsales;

/**
 *
 * @author RC_Student_Lab
 */
public class Main {

    public static void main(String[] args) {

        // sales data for 2 years (rows) and 3 quarters (columns)
        int[][] salesData = {
            {300, 150, 700},  // year 1
            {250, 200, 600}   // year 2
        };

        ProductSales sales = new ProductSales();

        int total = sales.TotalSales(salesData);
        double avg = sales.AverageSales(salesData);
        int max = sales.MaxSale(salesData);
        int min = sales.MinSale(salesData);

        // just display the results
        System.out.println("PRODUCT SALES REPORT 2025");
        System.out.println("----------------------------");
        System.out.println("Total sales: " + total);
        System.out.println("Average sales: " + (int)avg);
        System.out.println("Maximum sale: " + max);
        System.out.println("Minimum sale: " + min);
        System.out.println("----------------------------");
    }
}
