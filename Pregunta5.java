public class Pregunta5 {
    public static void main(String[] args) {
    
        System.out.println("Ingrese el primer número: "); // Pedimos el primer número
        int num1 = Integer.parseInt(System.console().readLine()); // Leemos y convertimos a entero
        System.out.println("Ingrese el segundo número: "); // Pedimos el segundo número
        int num2 = Integer.parseInt(System.console().readLine()); // Leemos y convertimos a entero

        if (num2 == 0) { // Verifica que el segundo número no sea cero
            System.out.println("Error: No se puede dividir entre cero"); // Muestra error
        } else if (num1 % num2 == 0) { // Verifica si el residuo es cero
            System.out.println(num1 + " ES divisible entre " + num2); // Es divisible
        } else {
            System.out.println(num1 + " NO es divisible entre " + num2); // No es divisible
        }
    }
}