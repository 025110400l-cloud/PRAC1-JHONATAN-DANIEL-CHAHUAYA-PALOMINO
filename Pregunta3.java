import java.util.Scanner;

public class Pregunta3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        double precioBase = 7.0;  // Precio base de la entrada en soles
        double precioFinal;       // Variable donde guardaremos el precio con descuento

        // Evaluamos la edad para aplicar el descuento correspondiente
        if (edad < 5) {
            // Menores de 5 años tienen 60% de descuento
            double descuento = precioBase * 0.60;
            precioFinal = precioBase - descuento;
            System.out.println("Descuento aplicado: 60%");

        } else if (edad > 60) {
            // Mayores de 60 años tienen 55% de descuento
            double descuento = precioBase * 0.55;
            precioFinal = precioBase - descuento;
            System.out.println("Descuento aplicado: 55%");

        } else {
            // Cualquier otra edad paga precio completo
            precioFinal = precioBase;
            System.out.println("Sin descuento.");
        }

        // Mostramos el precio final con 2 decimales
        System.out.printf("Precio de entrada: %.2f soles%n", precioFinal);

        sc.close();
    }
}
