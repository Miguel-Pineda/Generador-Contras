package control;

import java.util.ArrayList;
import java.util.Random;
import modelo.Palabras;

/*
 * Miguel Angel Pineda
 * Jonathan Cuero
 * Alejandro Gonzalez
 */

public class GeneradorContra {
    private final Palabras palabrasAG;
   
    public GeneradorContra(Palabras palabrasAG) {
        this.palabrasAG = palabrasAG;
    }
    
    public String generarContraseña(int longitud) {
        ArrayList<String> palabrasGE = palabrasAG.obtenerPalabras();

        if (palabrasGE.isEmpty()) {
            return "No hay palabras para generar la contraseña.";
        } 
        
        Random rand = new Random();
        StringBuilder contraseña = new StringBuilder();

        for (int i = 0; i < longitud; i++) {
            String palabra = palabrasGE.get(rand.nextInt(palabrasGE.size()));
            if (!palabra.isEmpty()) {
                int index = rand.nextInt(palabra.length());
                contraseña.append(palabra.charAt(index));
            }
        }
        return contraseña.toString();
    }
}