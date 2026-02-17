package org.NumerosArabigos;

// Importaciones
import org.NumerosArabigos.Controller.NumerosController;
import org.NumerosArabigos.Model.Numeros;

import  java.util.Scanner;


public class NumerosRomanos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         NumerosController controller = new NumerosController();

        try {
            System.out.print("Ingrese número (1-3999): ");
            int number = scanner.nextInt();

            Numeros result = controller.Convertidor(number);

            System.out.println("Número arábigo: " + result.getArabic());
            System.out.println("Número romano: " + result.getRoman());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}

