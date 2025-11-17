package views;

import models.Persona;

public class ShowConsole {

    public void showResult(int resultado, int valorBuscado) {
        if (resultado == -1) {
            System.out.println("El valor " + valorBuscado + " no se encontró");
        } else {
            System.out.println("El valor " + valorBuscado + " se encontró en la posición " + resultado);
        }
    }

    public void showPersonResult(Persona persona, String nombreBuscado) {
        if (persona == null) {
            System.out.println("La persona " + nombreBuscado + " no fue encontrada.");
        } else {
            System.out.println("Persona encontrada: " + persona.getNombre() + " (Edad: " + persona.getEdad() + ")");
        }
    }
}