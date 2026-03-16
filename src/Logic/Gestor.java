/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Logic;

import Domain.Producto;
import Domain.Archivo;
import java.util.ArrayList;

public class Gestor {

    private Archivo archivo;

    public Gestor() {

        archivo = new Archivo("productos.dat");
        archivo.crearArchivo();
    }

    public void guardarProducto(String id, String nombre, String precio) {

        try {

            int idInt = Integer.parseInt(id);
            float precioFloat = Float.parseFloat(precio);

            Producto producto = new Producto(idInt, nombre, precioFloat);

            archivo.guardarProducto(producto);

        } catch (NumberFormatException e) {

            System.out.println("Error en formato de datos");
        }
    }

    public ArrayList<Producto> mostrarProductos() {

        return archivo.leerProducto();
    }

    public Producto buscarProducto(String id) {

        try {

            int idInt = Integer.parseInt(id);

            return archivo.buscarProducto(idInt);

        } catch (NumberFormatException e) {

            return null;
        }
    }

    public void eliminarProducto(String id) {

        try {

            int idInt = Integer.parseInt(id);

            archivo.eliminarProducto(idInt);

        } catch (NumberFormatException e) {

            System.out.println("ID inválido");
        }
    }

    public void borrarRegistros() {

        archivo.eliminarTodosLosRegistros();
    }

    public void borrarArchivo() {

        archivo.eliminarArchivo();
    }
}