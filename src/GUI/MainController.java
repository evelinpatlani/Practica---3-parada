/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import Domain.Cliente;
import Domain.Producto;
import Logic.Gestor;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import java.util.ArrayList;

public class MainController {

    // Referencias a los contenedores de vistas
    @FXML private AnchorPane viewCrear;
    @FXML private AnchorPane viewBuscar;
    @FXML private AnchorPane viewMostrar;

    // Botones del menú
    @FXML private Button btnCrear;
    @FXML private Button btnBuscar;
    @FXML private Button btnMostrar;

    // Campos de Crear Producto
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtDescuento;

    // Campos de Buscar Producto
    @FXML private TextField txtBuscarId;
    @FXML private TextField txtResNombre;
    @FXML private TextField txtResPrecio;

    // Tabla de Mostrar Productos
    @FXML private TableView<Producto> tableProductos;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Float> colPrecio;

    private Gestor gestor;

    public void initialize() {
        gestor = new Gestor();
        
        // Configurar columnas de la tabla
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        
        // Mostrar vista inicial
        showCrearView();
    }

    // Métodos de navegación con estilos idénticos a tu referencia
    @FXML
    public void showCrearView() {
        viewCrear.setVisible(true);
        viewBuscar.setVisible(false);
        viewMostrar.setVisible(false);
        updateMenuStyles(btnCrear);
    }

    @FXML
    public void showBuscarView() {
        viewCrear.setVisible(false);
        viewBuscar.setVisible(true);
        viewMostrar.setVisible(false);
        updateMenuStyles(btnBuscar);
    }

    @FXML
    public void showMostrarView() {
        viewCrear.setVisible(false);
        viewBuscar.setVisible(false);
        viewMostrar.setVisible(true);
        actualizarTabla();
        updateMenuStyles(btnMostrar);
    }

    private void updateMenuStyles(Button activeBtn) {
        String baseStyle = "-fx-background-color: transparent; -fx-text-fill: white; -fx-alignment: CENTER_LEFT; -fx-padding: 10 20;";
        String activeStyle = "-fx-background-color: #89c4eb; -fx-text-fill: white; -fx-alignment: CENTER_LEFT; -fx-padding: 10 20; -fx-background-radius: 0 15 15 0;";
        
        btnCrear.setStyle(baseStyle);
        btnBuscar.setStyle(baseStyle);
        btnMostrar.setStyle(baseStyle);
        
        if (activeBtn != null) {
            activeBtn.setStyle(activeStyle);
        }
    }

    // Lógica de Negocio
    @FXML
    void guardarProducto() {

        String nombre = txtNombre.getText();
        String precio = txtPrecio.getText();

        String id = String.valueOf((int)(Math.random() * 1000));

        try {

            int idInt = Integer.parseInt(id);
            float precioFloat = Float.parseFloat(precio);

            Producto producto = new Producto(idInt, nombre, precioFloat);

            Cliente cliente = new Cliente();

            ArrayList<Producto> lista = cliente.enviarProducto(producto);

            if(lista != null){

                ObservableList<Producto> data =
                        FXCollections.observableArrayList(lista);

                tableProductos.setItems(data);
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        txtNombre.clear();
        txtPrecio.clear();
        txtDescuento.clear();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Éxito");
        alert.setHeaderText(null);
        alert.setContentText("Producto enviado al servidor.");
        alert.showAndWait();

        showMostrarView();
    }

    @FXML
    void buscarProducto() {
        String id = txtBuscarId.getText();
        // Aquí llamarías a tu método de búsqueda en el gestor
        // Por ahora simulamos la búsqueda en la lista actual
        Producto p = gestor.mostrarProductos().stream()
                .filter(prod -> String.valueOf(prod.getId()).equals(id))
                .findFirst().orElse(null);

        if (p != null) {
            txtResNombre.setText(p.getNombre());
            txtResPrecio.setText(String.valueOf(p.getPrecio()));
        } else {
            txtResNombre.clear();
            txtResPrecio.clear();
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No encontrado");
            alert.setContentText("No existe un producto con ese ID.");
            alert.showAndWait();
        }
    }

    @FXML
    void cancelarCrear() {
        txtNombre.clear();
        txtPrecio.clear();
        txtDescuento.clear();
        showMostrarView();
    }

    @FXML
    void salir() {
        System.exit(0);
    }

    private void actualizarTabla() {

        try{

            Cliente cliente = new Cliente();

            // pedimos lista enviando producto vacío
            Producto dummy = new Producto(0,"",0);

            ArrayList<Producto> lista = cliente.enviarProducto(dummy);

            if(lista != null){

                ObservableList<Producto> data =
                        FXCollections.observableArrayList(lista);

                tableProductos.setItems(data);
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}