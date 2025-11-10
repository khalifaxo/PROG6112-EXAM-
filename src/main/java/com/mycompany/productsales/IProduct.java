/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.productsales;

/**
 *
 * @author RC_Student_Lab
 */
public interface IProduct {

    // method for total sales
    int TotalSales(int[][] productSales);

    // method for average sales
    double AverageSales(int[][] productSales);

    // highest sale
    int MaxSale(int[][] productSales);

    // lowest sale
    int MinSale(int[][] productSales);
}
