import controllers.PersonaController;
import controllers.BusquedaBinaria;
import models.Persona;
import views.ShowConsole;

public class App {
    public static void main(String[] args) {

        ShowConsole view = new ShowConsole();
        PersonaController pController = new PersonaController();
        BusquedaBinaria bController = new BusquedaBinaria();

        Persona[] personas = {
                
                new Persona("Ana", 30),
                new Persona("Sofia", 24),
                new Persona("Juan", 25),
                new Persona("Pedro", 28),
                new Persona("Maria", 28),
                new Persona("Luis", 22),
                new Persona("Carmen", 27),
                new Persona("Ana", 30)
        };

        Persona resultadoPersona = pController.derechadByName(personas, "Pedro");
        view.showPersonResult(resultadoPersona, "Pedro");

        int[] numeros = {2, 4, 7, 10, 15, 20};
        boolean encontrado = bController.buscadaNumero(numeros, 10);
        System.out.println("Número encontrado: " + encontrado);
    }
}