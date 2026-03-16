/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Domain;


/**
 *
 * @author evelin
 */
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class Cliente {
    
    //ip del que crea el host
    private final String host = "10.42.0.1";
    private final int puerto = 3000;

    public ArrayList<Producto> enviarProducto(Producto producto){

        ArrayList<Producto> productos = null;

        try {

            Socket socket = new Socket(host, puerto);
            System.out.println("Conectado al servidor");

            ObjectOutputStream salida =
                    new ObjectOutputStream(socket.getOutputStream());

            ObjectInputStream entrada =
                    new ObjectInputStream(socket.getInputStream());

            //enviar producto
            salida.writeObject(producto);
            salida.flush();

            System.out.println("Producto enviado");

            //recibir lista actualizada
            productos = (ArrayList<Producto>) entrada.readObject();

            System.out.println("Lista recibida");

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return productos;
    }
}