public class Banco {
    public static void main(String[] args) {
        // Datos iniciales
        int saldoInicial = 1000;
        int retiroSemanal = 200;
        int semanas = 4;

        // Calcular saldo final
        int totalRetirado = retiroSemanal * semanas;
        int saldoFinal = saldoInicial - totalRetirado;

        // Mostrar resultados
        System.out.println("Saldo inicial: $" + saldoInicial);
        System.out.println("Total retirado en el mes: $" + totalRetirado);
        System.out.println("Saldo final en la cuenta: $" + saldoFinal);
    }
}