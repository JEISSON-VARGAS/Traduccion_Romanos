package org.NumerosArabigos.Service;
/*
Capa Service En Donde Se Implementa La Logica
 */
public class NumerosService {

    // Numero Arabigos
    private static final int[] NUMEROS = {
            1000, 900, 500, 400,
            100, 90, 50, 40,
            10, 9, 5, 4,
            1
    };

    // Numeros En Romano
    private static final String[] ROMANOS = {
            "M", "CM", "D", "CD",
            "C", "XC", "L", "XL",
            "X", "IX", "V", "IV",
            "I"
    };

    // Conversion De Numeros A Romanos
    public String Convertidor(int number) {

        if (number <= 0 || number > 3999) {
            throw new IllegalArgumentException("Número fuera de rango (1-3999)");
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < NUMEROS.length; i++) {
            while (number >= NUMEROS[i]) {
                result.append(ROMANOS[i]);
                number -= NUMEROS[i];
            }
        }

        return result.toString();
    }
}