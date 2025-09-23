public class Contador {
    public static void main(String[] args) {
        int contador = 0;
        int i = 1;

        while (i <= 100) {
            if (i % 2 == 0) {
                contador++;
            }
            i++;
        }

        System.out.println("En total, hay " + contador + " números pares entre 1 y 100.");
    }
}