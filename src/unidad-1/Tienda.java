public class Tienda {
    public static void main(String[] args) {
        double cam = 25, pan = 30;
        double d1 = 0.15, d2 = 0.05;

        double cam1 = cam - cam * d1;   // primera camiseta
        double pan1 = pan - pan * d1;   // pantalón
        double cam2 = cam1 - cam1 * d2; // segunda camiseta con descuento extra

        double total = cam1 + pan1 + cam2;

        System.out.println("Resumen de compra:");
        System.out.println(" - Camiseta 1 (15% desc): $" + cam1);
        System.out.println(" - Pantalón   (15% desc): $" + pan1);
        System.out.println(" - Camiseta 2 (20% desc): $" + cam2);
        System.out.println("---------------------------");
        System.out.println("TOTAL A PAGAR: $" + total);
    }
}
