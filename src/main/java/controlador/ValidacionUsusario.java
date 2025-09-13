package controlador;

import java.util.Scanner;


//Valida las entradas numericas del usuario 

public class ValidacionUsusario {
        static Scanner us = new Scanner(System.in);

    public int vUsuario(int min, int max) {
        int numero;
        while (true) {
            String op = us.nextLine().trim();
            try {
                numero = Integer.parseInt(op);
                if (numero >= min && numero <= max) {
                    return numero;
                } else {
                    System.out.println("**************************");
                    System.out.println("Debe ingresar un valor entre " + min + " y " + max + ".");
                    System.out.println("**************************");
                }
            } catch (NumberFormatException e) {
                System.out.println("**************************");
                System.out.println("Debe ingresar un numero valido.");
                System.out.println("**************************");
                System.out.println("Ingrese nuevamente el valor: ");
                
            }
        }
    }
}
