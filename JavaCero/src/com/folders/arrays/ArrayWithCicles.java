
package com.folders.arrays;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ArrayWithCicles {
    public static void main(String[] args) {
        int array[] = new int [5];
        int suma = 0;
        double promedio = 0;
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- Numeros almacenados ---");
        
        try {
            for (int i = 0; i < array.length ; i++) {
                array[i] = sc.nextInt();
                if(array[i] < 0 ){
                    System.out.println("no se permiten numeros negativos");
                }
            }
            
            for (int i = 0; i < array.length; i++) {
                suma += array[i];
            }
            
            promedio = (double) suma / array.length;
            
            System.out.println("Sumatoria: " + suma);
            System.out.println("Promedio: " + promedio);
            
        } catch (InputMismatchException e ) {
            System.out.println("ERROR: Solo puedes meter numeros enteros al arreglo");
        }
        
    }
}
