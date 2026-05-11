import java.util.Scanner;

public class Pregunta1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un carácter: ");
        char caracter = sc.next().charAt(0);
        char lower = Character.toLowerCase(caracter);
        if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
            System.out.println("'" + caracter + "' ES una vocal.");
        } else {
            System.out.println("'" + caracter + "' NO es una vocal.");
        }
        sc.close();
    }
}
