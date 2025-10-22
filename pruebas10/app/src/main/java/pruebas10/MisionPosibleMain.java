package pruebas10;

import java.util.ArrayList;
import java.util.InputMismatchException; // Para validar la entrada del usuario
import java.util.Scanner;

public class MisionPosibleMain {
    public static void main(String[] args) {
        String archivoConfig = "configuracion.txt";
        Scanner scanner = new Scanner(System.in);
        Escenario e = new Escenario("Nostromo");
        e.cargarConfiguracion(archivoConfig);
        System.out.println("--- ESTADO INICIAL DEL ESCENARIO ---");
        System.out.println(e);
        ArrayList<Bomba> bombas = e.getBombas();
        
        if (bombas.isEmpty()) {
            System.out.println("No hay bombas en el escenario para detonar.");
        } else {
            System.out.println("Seleccione la bomba a detonar:");
            for (int i = 0; i < bombas.size(); i++) {
                System.out.println(i + ": " + bombas.get(i).toString());
            }

            int seleccion = -1;
            boolean seleccionValida = false;
            
            while (!seleccionValida) {
                System.out.print("Ingrese el número de la bomba (0 a " + (bombas.size() - 1) + "): ");
                try {
                    seleccion = scanner.nextInt();
                    if (seleccion >= 0 && seleccion < bombas.size()) {
                        seleccionValida = true;
                    } else {
                        System.out.println("Error: Selección fuera de rango. Intente de nuevo.");
                    }
                } catch (InputMismatchException ex) {
                    System.out.println("Error: Debe ingresar un número.");
                    scanner.next();
                }
            }

            System.out.println("\n¡DETONANDO BOMBA!");
            bombas.get(seleccion).detonar();
            System.out.println("--- Fin de la detonación ---");
        }

   
        System.out.println("\n--- ESTADO FINAL DEL ESCENARIO ---");
        System.out.println(e);

        e.guardarConfiguracion(archivoConfig);
        
        System.out.println("\nPrograma terminado. Estado guardado en " + archivoConfig);
        scanner.close(); 
    }
}
