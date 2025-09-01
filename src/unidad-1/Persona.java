import java.util.Scanner;

public class Persona {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar los datos al usuario
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        System.out.print("Ingrese su altura en metros (ejemplo 1.75): ");
        double altura = sc.nextDouble();

        System.out.print("Ingrese la inicial de su nombre: ");
        char inicialNombre = sc.next().charAt(0); // Toma el primer carácter ingresado

        // Evaluar si es mayor de edad
        boolean esMayorDeEdad = (edad >= 18);

        // Mostrar los resultados
        System.out.println("\n--- Datos de la persona ---");
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura + " metros");
        System.out.println("Inicial del nombre: " + inicialNombre);
        System.out.println("¿Es mayor de edad?: " + esMayorDeEdad);

        sc.close();
    }
}
