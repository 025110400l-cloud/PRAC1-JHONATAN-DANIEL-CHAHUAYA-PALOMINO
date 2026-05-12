public class Pregunta2 {
    public static void main(String[] args) {
        /*
         * Se recorren los números del 1 al 100 con un bucle for
         * El operador % calcula el residuo de la división
         * Si el residuo entre 3 y 5 es 0 se imprime "funf"
         * Si el residuo entre 3 es 0 se imprime "drei"
         * Si el residuo entre 5 es 0 se imprime "funf"
         * Si no es múltiplo de ninguno se imprime el número
         */
        for (int i = 1; i <= 100; i++) { // Bucle que va del 1 al 100
            if (i % 3 == 0 && i % 5 == 0) { // Verifica si es múltiplo de 3 y 5
                System.out.println("funf"); // Imprime funf si es múltiplo de ambos
            } else if (i % 3 == 0) { // Verifica si es múltiplo solo de 3
                System.out.println("drei"); // Imprime drei
            } else if (i % 5 == 0) { // Verifica si es múltiplo solo de 5
                System.out.println("funf"); // Imprime funf
            } else {
                System.out.println(i); // Imprime el número normal
            }
        }
    }
}