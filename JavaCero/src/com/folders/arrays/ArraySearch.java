
package com.folders.arrays;

import java.util.InputMismatchException;
import java.util.Scanner;


/*
Desarrolla un programa en Java que permita al usuario crear un array de números enteros, llenarlo y buscar un número dentro de él.

El programa debe cumplir estos requisitos:

Primera etapa: creación del array
1. Solicitar al usuario cuántos números desea almacenar.
2. Validar que introduzca un número entero positivo.
3. Si introduce letras, decimales, cero o números negativos, solicitar nuevamente el tamaño.
4. Crear el array con el tamaño indicado.

Segunda etapa: captura de números
1. Recorrer el array mediante un ciclo.
2. Solicitar un número para cada posición.
3. Validar que cada entrada sea un número entero.
4. Si introduce un dato inválido, volver a solicitar el número de esa misma posición, sin reiniciar todo el programa.

Tercera etapa: búsqueda
1. Solicitar el número que desea buscar.
2. Recorrer el array.
3. Utilizar una variable boolean para determinar si fue encontrado.
4. Si existe, mostrar su índice.
5. Si no existe, informar que no se encontró.


*/

public class ArraySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size;
        int[] array;
        int i;
        int objetivo = 0;
        boolean encontrado = false;
        int indice = 0;
        //En esta parte iba declarando las variables mientras iba haciendo el código
        
        while(true){
            System.out.print("¿Cuantos numeros deseas almacenar? ");

            //hice un try-catch para poder capturar algún
            //posible error por algun valor mal puesto por el usuario
            try {
                size = sc.nextInt(); //esta es la variable a la que se le asigna el valor dado por el usuario
                if(size<0){ // esto para validar si es un numero positivo
                    System.out.println("No se aceptan numeros negativos");   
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
        
        for (i = 0; i < array.length; i++) { //Primeri "for", todos serán de tamaño array.lenght porque queremos recorrer todo el arreglo
            //este for es para ingresar cada valor correspondiente a cada posicion del arreglo
            while(true){ //un ciclo infinito, para hacer que el usuario digite una y otra vez hasta que ponga el tipo de valor correcto
                System.out.print("Ingresa el numero de la posición " + i + ": "); // un mensaje que pide al usuario el valor de cada posicion, cambiando con una variable incremental
                try {
                    int numeroXposicion = sc.nextInt(); //asignamos el valor que nos dio el usuario a una variable para poder manejarla mejor
                    if(numeroXposicion < 0){ //validamos que sea negativo, si es así se imprime el mensaje de este bloque y se reinicia el ciclo con el mismo valor "i"
                        System.out.println(">>Solo aceptamos positivos<<");
                        System.out.println("");
                    } else { // si no es negativo y no se captura la excepcion se asigna el valor dado por el usuario en posicion "i" del arreglo.
                        array[i] = numeroXposicion;
                        break; // y se rompe el ciclo para que siga iterando por el arreglo
                    }
                } catch (InputMismatchException e) {
                    System.out.println(">>Solo se aceptan Enteros<<");
                    System.out.println("");
                    sc.next(); // ya sabemos esta parte
                }
            }
        }
        
        
//        System.out.print("tu arreglo queda: { ");
//        
//        for (int j = 0; j < array.length; j++) {
//            System.out.print(array[j] + " " );
//        }
//        
//        System.out.println("}");
        
        
         
        
        while(true){ //ciclo infinito para que se cumpla este bloque hasta que llegue un break
            try {
                System.out.print("¿Que numero deseas buscar?: ");
                objetivo = sc.nextInt(); // numero q queremos encontrar
                if(objetivo<0){
                    System.out.println(">>No se aceptan numeros negativos<<");
                } else {
                    break; // se rompe el ciclo
                }
            } catch (InputMismatchException e) {
                System.out.println("Solo se aceptan numeros");
                sc.next();
            }
        }

        for (int j = 0; j < array.length; j++) { // ciclo para recorrer el arreglo
                if(objetivo == array[j]){ // si la variable objetivo es igual al valor actual de iteracion "j" se le asigna "true" a "encontrado"
                    encontrado = true;
                    indice = j; // indice es una variable q puse para saber en qué momento de j se encontró el objetivo
                    break;
                }
        }
        
        //Muestra de resultados
        System.out.println("========================================");
        if(encontrado){
            System.out.println("Numero encontrado.");
            System.out.println("Indice: " + indice); //indice que capturamos previamente
        } else{
            System.out.println("Este numero no se encuentra dentro del arreglo");
        }
        System.out.println("========================================");
        
    }
}
