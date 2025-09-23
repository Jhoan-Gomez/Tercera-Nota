import java.util.Scanner;

public class ArrayPromedio {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numeros = new int[10];
        int sum = 0;

        System.out.println("Ingresé 10 Números:");
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = input.nextInt();
            sum += numeros[i];
        }

        double promedio = (double) sum / numeros.length;

        System.out.println("Promedio: " + promedio);
    }
}
