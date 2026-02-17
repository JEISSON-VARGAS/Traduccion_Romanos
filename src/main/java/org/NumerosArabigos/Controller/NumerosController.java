package org.NumerosArabigos.Controller;

import org.NumerosArabigos.Model.Numeros;
import org.NumerosArabigos.Service.NumerosService;


public class NumerosController {
    private NumerosService Service = new NumerosService();

    public Numeros Convertidor(int number) {
        String roman = Service.Convertidor(number);
        return new Numeros(number, roman);
    }
}
