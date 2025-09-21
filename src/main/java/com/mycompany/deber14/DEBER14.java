/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.deber14;

/**
 *
 * @author User
 */
public class DEBER14 {

    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100.0);
    }

   
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10.0);
    }

    public static void main(String[] args) {
        double monto1 = 200.0;
        double monto2 = 500.0;

        double descuento1 = calcularDescuento(monto1);
        double totalFinal1 = monto1 - descuento1;

        double descuento2 = calcularDescuento(monto2, 15.0);
        double totalFinal2 = monto2 - descuento2;

        System.out.println("Compra 1:");
        System.out.println("Monto original: $" + monto1);
        System.out.println("Descuento aplicado: $" + descuento1);
        System.out.println("Monto final a pagar: $" + totalFinal1);
        System.out.println();

        System.out.println("Compra 2:");
        System.out.println("Monto original: $" + monto2);
        System.out.println("Descuento aplicado: $" + descuento2);
        System.out.println("Monto final a pagar: $" + totalFinal2);
    }
}

    

