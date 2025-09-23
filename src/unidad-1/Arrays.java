import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        int dato = consola.nextInt();
    int[] numbers = {dato};
    System.out.println(numbers.length);
}
}
