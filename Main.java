import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Usuario y contraseña predefinidos
        String usuarioCorrecto = "ADMIN";
        String contrasenaCorrecta = "1234";

        System.out.println("=== Sistema de Login ===");

        System.out.print("Ingrese usuario: ");
        String usuario = sc.nextLine();

        System.out.print("Ingrese contraseña: ");
        String contrasena = sc.nextLine();

        if (usuario.equals(usuarioCorrecto) && contrasena.equals(contrasenaCorrecta)) {
            System.out.println("Acceso permitido. Bienvenido " + usuario + "!");
        } else {
            System.out.println("Acceso denegado. Usuario o contraseña incorrectos.");
        }

        sc.close();
    }
}
