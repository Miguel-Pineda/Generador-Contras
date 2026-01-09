package modelo;
import java.util.ArrayList;

/*
 * Miguel Angel Pineda
 * Jonathan Cuero
 * Alejandro Gonzalez
 */

public class Palabras {
    private final ArrayList<String> palabrasA;
    
    public Palabras() {
        palabrasA = new ArrayList<>();
    }
    
    public void agregarPalabra(String palabra) {
        palabrasA.add(palabra);
    }
    
    public ArrayList<String> obtenerPalabras() {
        return palabrasA;
    }
    
    public void borrarPalabras() {
        palabrasA.clear();
    }
}