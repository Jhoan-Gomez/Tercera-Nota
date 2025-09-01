public class Constante {
    final double pi = 3.14159;
    final double radio = 5;

    public static void main(String[] args) {
        Constante circulo = new Constante();
        double area = circulo.pi * circulo.radio * circulo.radio;
        System.out.println("El área del círculo es: " + area);
    }
}
