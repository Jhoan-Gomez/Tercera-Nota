import java.util.Scanner;

public class MiniProyecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir tres números al usuario
        System.out.print("Introduce el primer número: ");
        double num1 = sc.nextDouble();

        System.out.print("Introduce el segundo número: ");
        double num2 = sc.nextDouble();

        System.out.print("Introduce el tercer número: ");
        double num3 = sc.nextDouble();

        // Calcular la media
        double media = (num1 + num2 + num3) / 3;

        // Mostrar el resultado
        System.out.println("La media de los tres números es: " + media);

        sc.close();
    }
}
