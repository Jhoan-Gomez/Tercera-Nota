import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);
        System.out.println("--- Factorial de un número ---");
        System.out.print("Ingrese un número: ");
        int numero = consola.nextInt();
        int factorial = 1;
        int i = 1;

        while (i <= numero) {
            factorial *= i;
            i++;
        }

        System.out.println("El factorial del número " + numero + " es: " + factorial);
        consola.close();
    }
}
