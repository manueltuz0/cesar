import java.util.Scanner;
public class CifradoCesarMenu {
    public static void main(String[] args) {
        // Se crea un objeto Scanner para leer datos del teclado
        Scanner sc = new Scanner(System.in);
        // Variable para guardar la opción del menú
        int opcion;
        // Ciclo do-while para que el menú se repita hasta que el usuario elija salir
        do {
            System.out.println("\n CIFRADO CESAR");
            System.out.println("1. Cifrar mensaje");
            System.out.println("2. Descifrar mensaje");
            System.out.println("3. Salir");
            System.out.print("Elige una opcion: ");
            // Se lee la opción que el usuario selecciona
            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el buffer del teclado
            if (opcion == 1) {
                System.out.print("Escribe el mensaje: ");
                String mensaje = sc.nextLine().toUpperCase(); 
                // Case convierte el mensaje a mayúsculas
                System.out.print("Numero de desplazamiento: ");
                int k = sc.nextInt();
                // guardará el mensaje 
                String cifrado = "";
                for (int i = 0; i < mensaje.length(); i++) {
                    //  carácter del mensaje
                    char letra = mensaje.charAt(i);
                    if (letra != ' ') {
                        // Fórmula del cifrado César
                        // Se desplaza la letra k posiciones en el alfabeto
                        letra = (char)((letra - 'A' + k) % 26 + 'A');
                    }
                    cifrado += letra;
                }
                // Se muestra el mensaje cifrado
                System.out.println("Mensaje cifrado: " + cifrado);
            }
            // OPCION 2: DESCIFRAR MENSAJE
            else if (opcion == 2) {
                // Se pide el mensaje cifrado
                System.out.print("Escribe el mensaje cifrado: ");
                String mensaje = sc.nextLine().toUpperCase();
                // Se pide el mismo desplazamiento usado para cifrar
                System.out.print("Numero de desplazamiento: ");
                int k = sc.nextInt();
                // Variable donde se guardará el mensaje descifrado
                String descifrado = "";
                // Se recorre cada letra del mensaje
                for (int i = 0; i < mensaje.length(); i++) {
                    char letra = mensaje.charAt(i);
                    // Si no es espacio se aplica el descifrado
                    if (letra != ' ') {
                        // Fórmula para descifrar (desplazar hacia atrás)
                        letra = (char)((letra - 'A' - k + 26) % 26 + 'A');
                    }
                    // Se agrega la letra descifrada al resultado
                    descifrado += letra;
                }
                System.out.println("Mensaje descifrado: " + descifrado);
            }
        } while (opcion != 3); 
        System.out.println("Programa finalizado.");

        sc.close();
    }
}
