import java.util.Scanner;

public class Pregunta4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese 5 números enteros:");

        // Leemos los 5 números
        System.out.print("Número 1: ");
        int num1 = sc.nextInt();

        System.out.print("Número 2: ");
        int num2 = sc.nextInt();

        System.out.print("Número 3: ");
        int num3 = sc.nextInt();

        System.out.print("Número 4: ");
        int num4 = sc.nextInt();

        System.out.print("Número 5: ");
        int num5 = sc.nextInt();

        // Asumimos que el primero es el menor para comparar con los demás
        int menor = num1;

        // Comparamos con cada número y actualizamos si encontramos uno menor
        if (num2 < menor) menor = num2;
        if (num3 < menor) menor = num3;
        if (num4 < menor) menor = num4;
        if (num5 < menor) menor = num5;

        // Mostramos el número menor encontrado
        System.out.println("El número menor es: " + menor);

        sc.close();
    }
}