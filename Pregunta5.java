import java.util.Scanner;

public class Pregunta5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Pedimos los dos números al usuario
        System.out.print("Ingrese el primer número entero: ");
        int num1 = sc.nextInt(); // El dividendo

        System.out.print("Ingrese el segundo número entero: ");
        int num2 = sc.nextInt(); // El posible divisor

        // Verificamos que el segundo número no sea cero
        if (num2 == 0) {
            System.out.println("Error: No se puede dividir entre cero.");

        } else if (num1 % num2 == 0) {
            // Si el residuo es 0, es divisible
            System.out.println(num1 + " ES divisible entre " + num2);

        } else {
            // Si el residuo no es 0, no es divisible
            System.out.println(num1 + " NO es divisible entre " + num2);
        }

        sc.close();
    }
}