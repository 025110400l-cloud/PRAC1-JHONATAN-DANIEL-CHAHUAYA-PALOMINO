import java.util.Scanner; // Importamos Scanner para leer datos del teclado

public class Pregunta5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); // Creamos el objeto Scanner
        
        System.out.print("Ingrese el primer número: ");
        int num1 = sc.nextInt(); // Leemos el primer número (dividendo)
        
        System.out.print("Ingrese el segundo número: ");
        int num2 = sc.nextInt(); // Leemos el segundo número (divisor)
        
        // Verificamos que el segundo número no sea cero
        if (num2 == 0) {
            System.out.print("Error: No se puede dividir entre cero"); // Error si es cero
        
        // Verificamos si num1 es divisible entre num2
        } else if (num1 % num2 == 0) {
            System.out.print(num1 + " ES divisible entre " + num2); // Es divisible
        
        } else {
            System.out.print(num1 + " NO es divisible entre " + num2); // No es divisible
        }
    }
}