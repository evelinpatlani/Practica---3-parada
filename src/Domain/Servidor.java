package Domain;

import Logic.Gestor;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {

    public Servidor(){

        final int puerto = 3000;

        try {

            ServerSocket servidor = new ServerSocket(puerto);
            System.out.println("Servidor esperando clientes...");

            Gestor gestor = new Gestor(); // 🔥 SOLO UNA VEZ

            while(true){

                Socket cliente = servidor.accept();
                System.out.println("Cliente conectado");

                ObjectInputStream entrada =
                        new ObjectInputStream(cliente.getInputStream());

                ObjectOutputStream salida =
                        new ObjectOutputStream(cliente.getOutputStream());

                // 🔥 LEER producto del cliente
                Producto producto = (Producto) entrada.readObject();

                // 🔥 SOLO guardar si tiene datos reales
                if(producto.getNombre() != null && !producto.getNombre().isEmpty()){
                    
                    gestor.guardarProducto(
                        String.valueOf(producto.getId()),
                        producto.getNombre(),
                        String.valueOf(producto.getPrecio())
                    );

                    System.out.println("Producto guardado: " + producto);
                }

                // 🔥 enviar lista actualizada
                ArrayList<Producto> productos = gestor.mostrarProductos();

                salida.writeObject(productos);
                salida.flush();

                cliente.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 MUY IMPORTANTE
    public static void main(String[] args) {
        new Servidor();
    }
}