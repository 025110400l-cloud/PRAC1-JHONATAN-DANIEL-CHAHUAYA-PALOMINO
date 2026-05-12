import java.util.Scanner; // Importamos Scanner para leer datos del teclado

public class Pregunta3 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); // Creamos el objeto Scanner
        
        System.out.print("Ingrese su edad: "); // Pedimos la edad al usuario
        int edad = sc.nextInt(); // Leemos la edad ingresada
        
        double precio = 7.0; // Precio base de la entrada en soles
        
        // Verificamos si el usuario tiene menos de 5 años
        if (edad < 5) {
            precio = precio - (precio * 0.60); // Aplicamos 60% de descuento
            System.out.println("Descuento del 60%"); // Mostramos el descuento aplicado
        
        // Verificamos si el usuario tiene más de 60 años
        } else if (edad > 60) {
            precio = precio - (precio * 0.55); // Aplicamos 55% de descuento
            System.out.println("Descuento del 55%"); // Mostramos el descuento aplicado
        
        // Si no aplica ningún descuento
        } else {
            System.out.println("Sin descuento"); // Mostramos que no hay descuento
        }
        
        System.out.print("Precio final: " + precio + " soles"); // Mostramos el precio final
    }
}