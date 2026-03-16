/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Domain;

import java.io.*;
import java.util.ArrayList;

public class Archivo {

    private String rutaArchivo;

    public Archivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public void crearArchivo() {

        File archivo = new File(rutaArchivo);

        try {

            if (!archivo.exists()) {

                archivo.createNewFile();

                //guardar lista vacía
                ObjectOutputStream oos =
                        new ObjectOutputStream(new FileOutputStream(archivo));

                oos.writeObject(new ArrayList<Producto>());
                oos.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void guardarProducto(Producto producto) {

        ArrayList<Producto> productos = leerProducto();

        productos.add(producto);

        sobrescribirArchivo(productos);
    }

    public ArrayList<Producto> leerProducto() {

        ArrayList<Producto> productos = new ArrayList<>();

        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream(rutaArchivo))) {

            productos = (ArrayList<Producto>) ois.readObject();

        } catch (EOFException e) {

            //archivo vacío

        } catch (Exception e) {
            e.printStackTrace();
        }

        return productos;
    }

    public void eliminarProducto(int id) {

        ArrayList<Producto> productos = leerProducto();

        productos.removeIf(p -> p.getId() == id);

        sobrescribirArchivo(productos);
    }

    public void eliminarTodosLosRegistros() {

        sobrescribirArchivo(new ArrayList<>());
    }

    public void eliminarArchivo() {

        File archivo = new File(rutaArchivo);

        if (archivo.exists()) {
            archivo.delete();
        }
    }

    private void sobrescribirArchivo(ArrayList<Producto> productos) {

        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {

            oos.reset(); // limpia referencias
            oos.writeObject(productos);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Producto buscarProducto(int id) {

        ArrayList<Producto> productos = leerProducto();

        for (Producto p : productos) {

            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }
}