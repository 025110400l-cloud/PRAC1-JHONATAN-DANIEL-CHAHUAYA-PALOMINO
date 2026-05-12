public class Pregunta2 {
    public static void main(String[] args) {
        
        // Recorremos los números del 1 al 100 con un bucle for
        for (int i = 1; i <= 100; i++) {
            
            // Verificamos si es múltiplo de 3 y 5 a la vez
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("funf"); // Imprimimos funf si es múltiplo de 3 y 5
            
            // Verificamos si es múltiplo solo de 3
            } else if (i % 3 == 0) {
                System.out.println("drei"); // Imprimimos drei si es múltiplo de 3
            
            // Verificamos si es múltiplo solo de 5
            } else if (i % 5 == 0) {
                System.out.println("funf"); // Imprimimos funf si es múltiplo de 5
            
            // Si no es múltiplo de ninguno imprimimos el número
            } else {
                System.out.println(i); // Imprimimos el número normal
            }
        }
    }
}