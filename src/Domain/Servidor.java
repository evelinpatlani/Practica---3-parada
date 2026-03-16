/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Domain;


import Logic.Gestor;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

/**
 *
 * @author evelin
 */
public class Servidor {
    

    public  Servidor (){
        //Puerto y host
        final int puerto = 3000;

        try {
             //se crea el servidor que atiende a un puerto
            ServerSocket socket = new ServerSocket(puerto);
             System.out.println("Servidor esperando cliente...");
            
            // Se atiende una conexion de un cliente
             Socket cliente = socket.accept();
             System.out.println("Cliente conectado");
                
             //se prepara el objeto a mandar
             Gestor gestor = new Gestor(); 
             
             ArrayList<Producto> productos = gestor.mostrarProductos();
             
           // ObjectInputStream entradaObjetos = new ObjectInputStream (entrada);
            ObjectOutputStream salida = new ObjectOutputStream (cliente.getOutputStream());
                
            //se envia el objeto
            salida.writeObject(productos);
            System.out.println("Lista enviada al cliente ");
            
            //se cierra el socket con el cliente
            cliente.close();
            socket.close();
        }catch (Exception e) {
            System.out.println(e);
        }
    }
}
