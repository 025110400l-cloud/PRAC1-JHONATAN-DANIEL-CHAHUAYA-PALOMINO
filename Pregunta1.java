import java.util.Scanner; // Importamos la clase Scanner para leer datos del teclado

public class Pregunta1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); // Creamos el objeto Scanner para leer del teclado
        
        System.out.print("Ingrese un carácter: "); // Mostramos mensaje al usuario
        
        char caracter = sc.next().charAt(0); // Leemos el carácter ingresado por el usuario
        
        // Comparamos el carácter con cada vocal
        if (caracter == 'a' || caracter == 'e' || caracter == 'i' || 
            caracter == 'o' || caracter == 'u') {
            
            System.out.print("ES una vocal"); // Si coincide con alguna vocal lo indicamos
            
        } else {
            
            System.out.print("NO es una vocal"); // Si no coincide con ninguna vocal lo indicamos
        }
    }
}
