import java.io.IOException;
import java.net.ServerSocket;

public class Servidor {

    private static final int PUERTO = 50000;
    public static void main(String[] args) {
        try(ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Servidor iniciado en el puerto: " + PUERTO);
            System.out.println("Esperando conexiones...");
        } catch (IOException e) {
            System.err.println("error: " + e.getMessage());
        }
    }
}
