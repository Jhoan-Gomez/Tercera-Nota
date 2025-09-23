import java.util.Scanner;

public class OperacionesM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Seleccione una operación ---");
        System.out.println("1) Sumar");
        System.out.println("2) Restar");
        System.out.println("3) Multiplicar");
        System.out.println("4) Dividir");
        int option = sc.nextInt();

        System.out.print("Ingrese el primer número: ");
        double num1 = sc.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = sc.nextDouble();

        if (option == 1) {
            System.out.println("Resultado: " + (num1 + num2));
        } else if (option == 2) {
            System.out.println("Resultado: " + (num1 - num2));
        } else if (option == 3) {
            System.out.println("Resultado: " + (num1 * num2));
        } else if (option == 4) {
            if (num2 != 0) {
                System.out.println("Resultado: " + (num1 / num2));
            } else {
                System.out.println("Error: División por cero");
            }
        } else {
            System.out.println("Opción no válida.");
        }
    }
}