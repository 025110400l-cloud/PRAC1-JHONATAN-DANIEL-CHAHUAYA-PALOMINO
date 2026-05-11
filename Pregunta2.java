public class Pregunta2 {
    public static void main(String[] args) {

        // Recorremos los números del 1 al 100 con un bucle for
        for (int i = 1; i <= 100; i++) {

            // Verificamos primero si es múltiplo de 3 Y de 5 a la vez
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("funf");      // Múltiplo de ambos → "funf"

            // Verificamos si es múltiplo solo de 3
            } else if (i % 3 == 0) {
                System.out.println("drei");      // Múltiplo de 3 → "drei"

            // Verificamos si es múltiplo solo de 5
            } else if (i % 5 == 0) {
                System.out.println("funf");      // Múltiplo de 5 → "funf"

            // Si no es múltiplo de ninguno, mostramos el número normal
            } else {
                System.out.println(i);           // Número normal
            }
        }
    }
}