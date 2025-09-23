import java.util.Arrays;
import java.util.Scanner;

public class Anagrama {

    public static boolean sonAnagramas(String palabra1, String palabra2) {
        // Normalizar: convertir a minúsculas y eliminar espacios
        palabra1 = palabra1.toLowerCase().replaceAll("\\s+", "");
        palabra2 = palabra2.toLowerCase().replaceAll("\\s+", "");

        // Si tienen distinta longitud, no pueden ser anagramas
        if (palabra1.length() != palabra2.length()) {
            return false;
        }

        // Convertir en arreglos de caracteres y ordenarlos
        char[] letras1 = palabra1.toCharArray();
        char[] letras2 = palabra2.toCharArray();

        Arrays.sort(letras1);
        Arrays.sort(letras2);

        // Comparar los arreglos ordenados
        return Arrays.equals(letras1, letras2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir palabras al usuario
        System.out.print("Ingresa la primera palabra: ");
        String palabra1 = sc.nextLine();

        System.out.print("Ingresa la segunda palabra: ");
        String palabra2 = sc.nextLine();

        // Verificar si son anagramas
        if (sonAnagramas(palabra1, palabra2)) {
            System.out.println("Sí son anagramas.");
        } else {
            System.out.println("No son anagramas.");
        }

        sc.close();
    }
}

