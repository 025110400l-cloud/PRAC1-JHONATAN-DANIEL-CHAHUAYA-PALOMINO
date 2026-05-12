public class Pregunta3 {
    public static void main(String[] args) {
        
        System.out.println("Ingrese su edad: "); // Pedimos la edad al usuario
        Double edad = Double.parseDouble(System.console().readLine()); // Leemos y convertimos la edad
        Double precio = 7.0; // Precio base de la entrada en soles

        if (edad < 5) { // Verifica si tiene menos de 5 años
            precio = precio - (precio * 0.60); // Aplica 60% de descuento
            System.out.println("Descuento del 60%"); // Muestra el descuento aplicado
            System.out.println("Precio final: " + precio + " soles"); // Muestra el precio final
        } else if (edad > 60) { // Verifica si tiene más de 60 años
            precio = precio - (precio * 0.55); // Aplica 55% de descuento
            System.out.println("Descuento del 55%"); // Muestra el descuento aplicado
            System.out.println("Precio final: " + precio + " soles"); // Muestra el precio final
        } else {
            System.out.println("Sin descuento"); // No aplica descuento
            System.out.println("Precio final: " + precio + " soles"); // Muestra el precio final
        }
    }
}