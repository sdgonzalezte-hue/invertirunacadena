package invertirunacadena;

import java.util.Scanner;
import java.util.Stack;



public class InvertirCadenapilas {

public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        Stack<Character> pila = new Stack<>();

        String texto;
        String invertida = "";
        int opcion;
        char caracter;

        System.out.print("Ingrese una cadena: ");
        texto = leer.nextLine();

        for (int i = 0; i < texto.length(); i++) {
            pila.push(texto.charAt(i));
        }

        while (!pila.isEmpty()) {
            invertida = invertida + pila.pop();
        }

        System.out.println("Cadena invertida: " + invertida);

        do {
            System.out.println("\nMENU");
            System.out.println("1. Eliminar caracter");
            System.out.println("2. Agregar caracter");
            System.out.println("3. Buscar caracter");
            System.out.println("4. Salir");
            System.out.print("Seleccione opcion: ");
            opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese caracter a eliminar: ");
                    caracter = leer.nextLine().charAt(0);
                    invertida = invertida.replace(
                        String.valueOf(caracter), "");
                    System.out.println("Resultado: " + invertida);
                    break;

                case 2:
                    System.out.print("Ingrese caracter a agregar: ");
                    caracter = leer.nextLine().charAt(0);
                    invertida = invertida + caracter;
                    System.out.println("Resultado: " + invertida);
                    break;

                case 3:
                    System.out.print("Ingrese caracter a buscar: ");
                    caracter = leer.nextLine().charAt(0);

                    if (invertida.indexOf(caracter) != -1) {
                        System.out.println("Caracter encontrado.");
                    } else {
                        System.out.println("Caracter no encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 4);
    }
}