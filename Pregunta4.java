import java.util.Scanner; // Importamos Scanner para leer datos del teclado

public class Pregunta4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); // Creamos el objeto Scanner
        
        // Pedimos los 5 números al usuario
        System.out.print("Número 1: ");
        int num1 = sc.nextInt(); // Leemos el primer número
        
        System.out.print("Número 2: ");
        int num2 = sc.nextInt(); // Leemos el segundo número
        
        System.out.print("Número 3: ");
        int num3 = sc.nextInt(); // Leemos el tercer número
        
        System.out.print("Número 4: ");
        int num4 = sc.nextInt(); // Leemos el cuarto número
        
        System.out.print("Número 5: ");
        int num5 = sc.nextInt(); // Leemos el quinto número
        
        int menor = num1; // Asumimos que el primer número es el menor
        
        if (num2 < menor) menor = num2; // Comparamos con el segundo número
        if (num3 < menor) menor = num3; // Comparamos con el tercer número
        if (num4 < menor) menor = num4; // Comparamos con el cuarto número
        if (num5 < menor) menor = num5; // Comparamos con el quinto número
        
        System.out.print("El número menor es: " + menor); // Mostramos el menor
    }
}