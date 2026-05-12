public class Pregunta1 {
    public static void main(String[] args) {
        /*
         * Se lee un carácter ingresado por el usuario
         * y se determina si es o no una vocal
         */
        System.out.println("Ingrese un carácter: ");
        String linea = System.console().readLine();
        char caracter = linea.charAt(0);

        if (caracter == 'a' || caracter == 'e' || caracter == 'i' ||
            caracter == 'o' || caracter == 'u') {
            System.out.println("'" + caracter + "' ES una vocal");
        } else {
            System.out.println("'" + caracter + "' NO es una vocal");
        }
    }
}