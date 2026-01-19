import java.util.Scanner;

public class Alumno{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nombre = solicitarTexto(scanner,
                "Introduce tu nombre: ",
                "El nombre no puede contener números ni símbolos.");
        String apellido = solicitarTexto(scanner,
                "Introduce tu apellido: ",
                "El apellido no puede contener números ni símbolos.");
        String email = solicitarEmail(scanner);
        String telefono = solicitarTelefono(scanner);

        System.out.println("\nDatos recogidos correctamente:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Email: " + email);
        System.out.println("Teléfono: " + telefono);
    }

    private static String solicitarTexto(Scanner scanner, String mensaje,
                                         String error) {
        scanner.nextLine();
        String dato;
        while (true) {
            System.out.print(mensaje);
            dato = scanner.nextLine();
            if (esTextoValido(dato)) {
                return dato;
            }
            System.out.println(error);
        }
    }

    private static boolean esTextoValido(String texto) {
        if (texto == null || texto.isEmpty()) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            // Permitimos letras y espacios.
            if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
                return false;
            }
        }
        return true;
    }

    private static String solicitarEmail(Scanner scanner) {
        String email;
        while (true) {
            System.out.print("Introduce tu email: ");
            email = scanner.nextLine();
            if (email.contains("@")) {
                String dominio = email.substring(email.lastIndexOf("@") + 1);
                if (dominio.equals("gmail.com") || dominio.equals("liceolapaz.net")) {
                    return email;
                }
            }
            System.out.println("El email debe contener '@' y ser de dominio 'gmail.com' o 'liceolapaz.net'.");
        }
    }

    private static String solicitarTelefono(Scanner scanner) {
        String telefono;
        while (true) {
            System.out.print("Introduce tu teléfono (13 dígitos, empezando por 0034): ");
            telefono = scanner.nextLine();
            if (esTelefonoValido(telefono)) {
                return telefono;
            }
            System.out.println("El teléfono debe tener 13 dígitos y empezar por 0034.");
        }
    }

    private static boolean esTelefonoValido(String telefono) {
        if (telefono == null || telefono.length() != 13) {
            return false;
        }
        if (!telefono.startsWith("0034")) {
            return false;
        }
        for (int i = 0; i < telefono.length(); i++) {
            if (!Character.isDigit(telefono.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}