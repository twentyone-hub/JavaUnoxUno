package com.folders.exceptions;


public class App4 {
    public static void main(String[] args) {

        try {

            double nota = Double.parseDouble("hola");

        } catch (NumberFormatException e) {

            System.out.println("Debes introducir un numero.");

        }

    }
}
