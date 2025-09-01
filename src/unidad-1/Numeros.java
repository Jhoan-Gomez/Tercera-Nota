import java.util.Scanner;

public class Numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar al usuario tres números
        System.out.print("Ingrese el primer número: ");
        int num1 = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int num2 = sc.nextInt();

        System.out.print("Ingrese el tercer número: ");
        int num3 = sc.nextInt();

        // Comparar con operadores de comparación y lógicos
        if (num1 > num2 && num1 < num3) {
            System.out.println("El primer número (" + num1 + ") es mayor que el segundo (" + num2 + ") y menor que el tercero (" + num3 + ").");
        } else {
            System.out.println("La condición no se cumple: el primer número NO está entre el segundo y el tercero.");
        }

        sc.close();
    }
}

