package com.example.formulariodeber;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class HelloController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtStock;

    @FXML
    private Label lblValidacion;


    @FXML
    private TableView<Producto> tblProductos;

    @FXML
    private TableColumn<Producto,Integer> colId;

    @FXML
    private TableColumn<Producto,String> colNombre;

    @FXML
    private TableColumn<Producto,Double> colPrecio;

    @FXML
    private TableColumn<Producto,Integer> colStock;

    @FXML
    public void initialize() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        colNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre"));

        colPrecio.setCellValueFactory(
                new PropertyValueFactory<>("precio"));

        colStock.setCellValueFactory(
                new PropertyValueFactory<>("stock"));
    }

    private void cargarDatos() {

        ObservableList<Producto> lista =
                FXCollections.observableArrayList();

        String sql = "SELECT * FROM productos";

        try(Connection con = Conexion.getConexion();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()) {

                lista.add(new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                ));
            }

            tblProductos.setItems(lista);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @FXML private void guardar() {
        if(txtNombre.getText().isEmpty() ||
                txtPrecio.getText().isEmpty() ||
                txtStock.getText().isEmpty()) {
            lblValidacion.setText("Complete todos los campos.");
            return;
        }
        String sql = "INSERT INTO productos(nombre,precio,stock)"
                + " VALUES(?,?,?)";
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, txtNombre.getText());
            ps.setDouble(2, Double.parseDouble(txtPrecio.getText()));
            ps.setInt (3, Integer.parseInt(txtStock.getText()));
            ps.executeUpdate();
            lblValidacion.setText("Producto Guardado correctamente");
            limpiar();
        } catch(Exception e){
            lblValidacion.setText("Error al guardar la base de datos");
            e.printStackTrace();
        }
    }
    @FXML
    private void limpiar() {
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();
        lblValidacion.setText("Se ha limpiado los Registros");
    }

    @FXML
    private void mostrar(){
        cargarDatos();
        lblValidacion.setText("Muestra Completa");
    }

    @FXML
    private void salir() {
        System.exit(0);
    }


    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
