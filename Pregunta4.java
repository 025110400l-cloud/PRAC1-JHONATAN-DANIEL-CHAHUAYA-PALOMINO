public class Pregunta4 {
    public static void main(String[] args) {
        
        System.out.println("Ingrese el número 1: "); // Pedimos el primer número
        int num1 = Integer.parseInt(System.console().readLine()); // Leemos y convertimos a entero
        System.out.println("Ingrese el número 2: "); // Pedimos el segundo número
        int num2 = Integer.parseInt(System.console().readLine()); // Leemos y convertimos a entero
        System.out.println("Ingrese el número 3: "); // Pedimos el tercer número
        int num3 = Integer.parseInt(System.console().readLine()); // Leemos y convertimos a entero
        System.out.println("Ingrese el número 4: "); // Pedimos el cuarto número
        int num4 = Integer.parseInt(System.console().readLine()); // Leemos y convertimos a entero
        System.out.println("Ingrese el número 5: "); // Pedimos el quinto número
        int num5 = Integer.parseInt(System.console().readLine()); // Leemos y convertimos a entero

        int menor = num1; // Asumimos que el primer número es el menor
        if (num2 < menor) menor = num2; // Comparamos con el segundo número
        if (num3 < menor) menor = num3; // Comparamos con el tercer número
        if (num4 < menor) menor = num4; // Comparamos con el cuarto número
        if (num5 < menor) menor = num5; // Comparamos con el quinto número

        System.out.println("El número menor es: " + menor); // Mostramos el menor
    }
}