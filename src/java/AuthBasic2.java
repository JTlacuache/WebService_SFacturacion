import java.util.Base64;
import java.util.Scanner;

public class AuthBasic2 {

    private static final String USUARIO = "admin";
    private static final String PASSWORD = "1234";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Verificar Auth Basic");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");

            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1":
                    verificarAuth(scanner);
                    break;
                case "2":
                    salir = true;
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        }

        scanner.close();
    }

    private static void verificarAuth(Scanner scanner) {
        System.out.print("\nIngrese usuario: ");
        String usuarioIngresado = scanner.nextLine().trim();

        System.out.print("Ingrese password: ");
        String passwordIngresado = scanner.nextLine().trim();

        // Credenciales quemadas codificadas
        String credencialesQuemadas = USUARIO + ":" + PASSWORD;
        String base64Quemado = Base64.getEncoder().encodeToString(credencialesQuemadas.getBytes());

        // Credenciales ingresadas codificadas
        String credencialesIngresadas = usuarioIngresado + ":" + passwordIngresado;
        String base64Ingresado = Base64.getEncoder().encodeToString(credencialesIngresadas.getBytes());

        // Header simulado
        String authHeader = "Basic " + base64Ingresado;

        System.out.println("\n===== COMPARACION BASE64 =====");
        System.out.println("Credenciales quemadas  : " + credencialesQuemadas);
        System.out.println("Base64 quemado         : " + base64Quemado);
        System.out.println("------");
        System.out.println("Credenciales ingresadas: " + credencialesIngresadas);
        System.out.println("Base64 ingresado       : " + base64Ingresado);
        System.out.println("------");
        System.out.println("Son iguales (equals)   : " + base64Quemado.equals(base64Ingresado));

        System.out.println("\n===== RESULTADO AUTORIZACION =====");
        if (autorizado(authHeader)) {
            System.out.println("ACCESO CONCEDIDO");
        } else {
            System.out.println("ACCESO DENEGADO");
        }
    }

    private static boolean autorizado(String auth) {
        if (auth == null || !auth.startsWith("Basic ")) return false;
        String decoded = new String(Base64.getDecoder().decode(auth.substring(6)));
        String[] partes = decoded.split(":", 2);
        return partes.length == 2
            && USUARIO.equals(partes[0])
            && PASSWORD.equals(partes[1]);
    }
}