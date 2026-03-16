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

    public Servidor(){

        final int puerto = 3000;

        try {

            ServerSocket servidor = new ServerSocket(puerto);
            System.out.println("Servidor esperando clientes...");

            while(true){

                Socket cliente = servidor.accept();
                System.out.println("Cliente conectado");

                Gestor gestor = new Gestor();

                ArrayList<Producto> productos = gestor.mostrarProductos();

                ObjectOutputStream salida =
                        new ObjectOutputStream(cliente.getOutputStream());

                salida.writeObject(productos);

                salida.flush();

                cliente.close();
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}