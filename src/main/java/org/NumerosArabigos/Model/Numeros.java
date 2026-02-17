package org.NumerosArabigos.Model;
/*
Capa Model De Datos
 */
public class Numeros {
    private final int Arabic;
    private final String Roman;

    public Numeros(int arabic, String roman) {
        this.Arabic = arabic;
        this.Roman = roman;
    }
    public int getArabic() {
        return Arabic;
    }
    public String getRoman() {
        return Roman;
    }
}
