package mbernardoc.uea.tareasemana11;

import java.util.Scanner;

/**
 * TareaSemana11
 * Aplicacion de consola que traduce palabras entre ingles y espanol.
 * Usa un menu simple y un diccionario en memoria.
 * Solo traduce palabras que existen en el diccionario.
 */
public class TareaSemana11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Instancia del traductor (evita el error en las llamadas de metodo)
        Traductor traductor = new Traductor();

        int opcion;
        do {
            System.out.println("==================== MENU ====================");
            System.out.println("1. Traducir una frase");
            System.out.println("2. Agregar palabras al diccionario");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la frase a traducir: ");
                    String frase = scanner.nextLine();
                    System.out.println("Traduccion: " + traductor.traducir(frase));
                    break;
                case 2:
                    System.out.print("Ingrese la palabra en ingles: ");
                    String ingles = scanner.nextLine().toLowerCase();
                    System.out.print("Ingrese la traduccion en espanol: ");
                    String espanol = scanner.nextLine().toLowerCase();
                    traductor.agregarPalabra(ingles, espanol);
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion invalida, intente de nuevo.");
                    break;
            }
            System.out.println();

        } while (opcion != 0);

        scanner.close();
    }
}
