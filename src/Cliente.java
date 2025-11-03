import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;

    public static void main(String[] args) {

        try (Socket socket = new Socket(HOST, PUERTO);
             DataInputStream entrada = new DataInputStream(socket.getInputStream());
             DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
             Scanner scanner = new Scanner(System.in);) {

            System.out.println("Conectandose al servidor en " + HOST + " : " + PUERTO);
            System.out.println("Los comandos disponibles son: fecha, hora, sistema y salir.");

            String respuesta;
            String comando;

            while (true) {
                System.out.println("\n> ");
                comando = scanner.nextLine();

                if (comando.isEmpty()) continue;

                salida.writeUTF(comando);

                if (comando.equalsIgnoreCase("salir")) {
                    respuesta = entrada.readUTF();
                    System.out.println(respuesta);
                    break;
                }
                respuesta = entrada.readUTF();
                System.out.println("Servidor: " + respuesta);
            }
        } catch (IOException e) {
            System.out.println("Error en la conexión (CLIENTE) " + e.getMessage());
        }

    }

}
