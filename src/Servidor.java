import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;

public class Servidor {

    private static final int PUERTO = 50000;
    public static void main(String[] args) {
        try(ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Servidor iniciado en el puerto: " + PUERTO);
            System.out.println("Esperando conexiones...");

            while(true) {
                Socket socketCliente = servidor.accept();
                System.out.println("Cliente conectado desde: " + socketCliente.getInetAddress());

                new Thread(new ManejadorCliente(socketCliente)).start();
            }
        } catch (IOException e) {
            System.err.println("error: " + e.getMessage());
        }
    }
}

class ManejadorCliente implements Runnable {

    private final Socket socketCliente;

    public ManejadorCliente(Socket socketCliente) {
        this.socketCliente = socketCliente;
    }
    @Override
    public void run() {
        try(DataInputStream entrada = new DataInputStream(socketCliente.getInputStream());
            DataOutputStream salida = new DataOutputStream(socketCliente.getOutputStream())
        ) {
           String comando;
           while(true) {
               comando = entrada.readUTF().trim().toLowerCase();
               switch (comando) {
                   case "salir":
                       salida.writeUTF("Adiós. Conexión cerrada por el servidor.");
                       return;
                   case "fecha":
                       String fecha = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
                       salida.writeUTF("Fecha actual: " + fecha);
                       break;
                   case "hora":
                       String hora = new SimpleDateFormat("HH:mm:ss").format(new Date());
                       salida.writeUTF("Hora actual: " + hora);
                       break;
                   case "sistema":
                       String osName = System.getProperty("os.name");
                       String osVersion = System.getProperty("os.version");
                       break;
                   default:
                       salida.writeUTF("Comando no reconocido. Usa: fecha, hora, sistema o salir.");
               }
           }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {

            try {
                socketCliente.close();
                System.out.println("Cliente: " +socketCliente.getInetAddress() + " desconectado.");
            } catch (IOException e) {
                System.err.println("Error al cerrar el socket del cliente: " + e.getMessage());
            }

        }



    }
}


