package controllers;

public class BusquedaBinaria {

    public boolean buscadaNumero(int[] numeros, int valor) {
        int izquierda = 0;
        int derecha = numeros.length - 1;

        while (izquierda <= derecha) {
            int mitad = (izquierda + derecha) / 2;

            if (numeros[mitad] == valor) {
                return true;
            }
            if (valor < numeros[mitad]) {
                derecha = mitad - 1;
            } else {
                izquierda = mitad + 1;
            }
        }
        return false;
    }
}