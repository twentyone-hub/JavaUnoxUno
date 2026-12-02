package com.folders.arrays;

import java.util.Scanner;

public class ArraysWithScanner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arreglo[] = new int[5];

        for (int i = 0; i < arreglo.length; i++) {
            System.out.print("Ingrese el numero para la posicion " + i + ": " );
            arreglo[i] = sc.nextInt();
        }
            sc.close();
            
        System.out.println("\n--Valores almacenados--");
        
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[ i ]);
        }
        
        System.out.println( "\nCantidad de elementos: " + arreglo.length );

        /*
            System.out.println("Ingrese el numero para la posicion 0: ");
            arreglo[0] = sc.nextInt();
            
            System.out.println("Ingrese el numero para la posicion 0: ");
            arreglo[1] = sc.nextInt();
            
            System.out.println("Ingrese el numero para la posicion 0: ");
            arreglo[2] = sc.nextInt();
            
            System.out.println("Ingrese el numero para la posicion 0: ");
            arreglo[3] = sc.nextInt();
            
            System.out.println("Ingrese el numero para la posicion 0: ");
            arreglo[4] = sc.nextInt();
         */
    }

}
