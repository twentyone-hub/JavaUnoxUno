package com.folders.arrays;

import java.util.InputMismatchException;
import java.util.Scanner;

public class StrongerArray {
    public static void main(String[] args) {
        
        
        int array[] = new int [5];
        int edad = 0;
        Scanner sc = new  Scanner(System.in);
        int sumatoria = 0;
        double promedio;
        //String entrada = "";
        
        for( int i=0; i < array.length; i++ ){
            while(true){        
                try {
                    System.out.printf("Ingrese una edad para la posicion " + i + ": ");
                    edad = sc.nextInt();
                   
                    if(edad < 0){
                        System.out.println(">>Edad invalida, no se permiten negativos, intente de nuevo<<");
                        System.out.println("");
                    } else{
                        array[i] = edad;
                        break;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Debes poner un numero.");
                    sc.next();
                }
            }
        }
        
        for (int t = 0; t < array.length; t++) {
            sumatoria += array[t];
        }        
        promedio = (double) sumatoria / array.length;
        System.out.println("\n--- Edades almacenadas ---");
        for (int r = 0; r < array.length; r++) {
            System.out.println(array[r]);
        }
        
        System.out.println("\nSumatoria: " + sumatoria);
        
        System.out.println("Promedio: " + promedio);
    }
}
