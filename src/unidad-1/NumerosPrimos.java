import java.util.Scanner;

public class NumerosPrimos {

    // Función que determina si un número es primo
    public static boolean esPrimo(int n) {
        if (n <= 1) {
            return false;
        }
        // Basta revisar hasta la raíz cuadrada de n
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Parte 1: Verificar si un número ingresado es primo
        System.out.print("Ingresa un número: ");
        int numero = sc.nextInt();

        if (esPrimo(numero)) {
            System.out.println(numero + " es un número primo.");
        } else {
            System.out.println(numero + " NO es un número primo.");
        }

        // Parte 2: Imprimir los primos entre 1 y 100
        System.out.println("\nNúmeros primos entre 1 y 100:");
        for (int i = 1; i <= 100; i++) {
            if (esPrimo(i)) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
