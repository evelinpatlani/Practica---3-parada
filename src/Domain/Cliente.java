/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Domain;

import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;

/**
 *
 * @author evelin
 */
public class Cliente {
    
    
    public Cliente() {
        
        
        final int puerto = 3000;
        String host = "localhost";

        try {
             //se conecta el cliente
            Socket socket = new Socket(host,puerto);
            System.out.println("Conectado al servidor");
          
                
            //leer datos del cliente
           ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());
            
            
            ArrayList<Producto> productos = (ArrayList<Producto>) entrada.readObject();
          System.out.println("Productos recibidos:");
          
            for (Producto p : productos) {
                System.out.println(p);
            }

            socket.close();
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
