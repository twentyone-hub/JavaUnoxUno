
package com.folders.arrays;

import java.util.InputMismatchException;
import java.util.Scanner;

/*

Vamos a modificar nuestro programa anterior para conseguir este comportamiento.

Nuevos requisitos:
1. El usuario introduce los elementos del array.
2. Introduce el número que desea buscar.
3. El programa recorre todo el array.
4. Cada vez que encuentra una coincidencia, muestra su índice.
5. Cuenta cuántas coincidencias encontró.
6. Si no encuentra ninguna, muestra un mensaje indicándolo.

Restricciones:
- Utiliza for.
- Utiliza boolean.
- Utiliza un contador int.
- No utilices break en la búsqueda.
- No utilices métodos propios.
- No utilices Arrays.

*/

public class ArraySearchV2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size;
        int[] array;
        int objetivo = 0;
        boolean encontrado = false;
        int indice = 0;
        int counter = 0;
        //En esta parte iba declarando las variables mientras iba haciendo el código
        
        while(true){
            System.out.print("¿Cuantos numeros deseas almacenar? ");

            //hice un try-catch para poder capturar algún
            //posible error por algun valor mal puesto por el usuario
            try {
                size = sc.nextInt(); //esta es la variable a la que se le asigna el valor dado por el usuario
                if(size<=0){ // esto para validar que el tamaño del array sea mayor a cero
                    System.out.println("El tamaño debe ser mayor a cero");   
                    System.out.println(""); //no puse break para q siga y reinicie la accion
                } else { // en caso de q el valor no sea negativo ni se capture un error, se ejecuta este bloque
                    array = new int [size]; //se crea un arreglo del tamaño dado por el usuario
                    break; // el break nos permite salir del bucle infinito
                }     
            } catch (InputMismatchException e) { //acá atrapamos la excepción
                System.out.println("Solo puedes ingresar numeros enteros"); // un mensaje para indicarle al usuario lo q debe ingresar
                System.out.println(""); //acá un salto de linea
                sc.next(); //esto nos permite limpiar y reusar el objeto Scanner q creamos
            }
        }
        System.out.println("");
        
        // ingresa cada valor del arreglo
        for (int i = 0; i < array.length; i++) { //Primeri "for", todos serán de tamaño array.lenght porque queremos recorrer todo el arreglo
            //este for es para ingresar cada valor correspondiente a cada posicion del arreglo
            while(true){ //un ciclo infinito, para hacer que el usuario digite una y otra vez hasta que ponga el tipo de valor correcto
                System.out.print("Ingresa el numero de la posición [" + i + "] : "); // un mensaje que pide al usuario el valor de cada posicion, cambiando con una variable incremental
                try {
                    int numeroXposicion = sc.nextInt();

                    array[i] = numeroXposicion;

                    break;
                } catch (InputMismatchException e) {
                    System.out.println(">>Solo se aceptan Enteros<<");
                    System.out.println("");
                    sc.next(); // ya sabemos esta parte
                }
            }
        }
        System.out.println("");
        
//        System.out.print("tu arreglo queda: { ");
//        
//        for (int j = 0; j < array.length; j++) {
//            System.out.print(array[j] + " " );
//        }
//        
//        System.out.println("}");
        
        
         
        //digitar el objetivo
        while(true){ //ciclo infinito para que se cumpla este bloque hasta que llegue un break
            try {
                System.out.print("\n¿Que numero deseas buscar?: ");
                objetivo = sc.nextInt(); // numero q queremos encontrar
                break; // rompemos el ciclo
            } catch (InputMismatchException e) {
                System.out.println("Solo se aceptan numeros");
                sc.next();
            }
        }

        //busqueda del numero
        for (int j = 0; j < array.length; j++) { // ciclo para recorrer el arreglo y buscar el numero objetivo
                if(objetivo == array[j]){
                    encontrado = true;
                } 
        }
        
        
        if(encontrado){
            System.out.println("Numero encontrado.");
            for (int i = 0; i <array.length; i++) {
                if(objetivo == array[i]){
                    System.out.println("Posicion: " + i);              
                }
            } 
        } else {
            System.out.println("Este numero no se encuentra en el arreglo.");
        }

        sc.close();
    }
    
}
