package controller;

import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn;
import model.MaterialBibliografico;
import repository.MaterialRepository;



public class BibliotecaController {

    @FXML
    private TextField txtBuscar;

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtTitulo;

    @FXML
    private TextField txtPaginas;

    @FXML
    private TextField txtEdicion;

    @FXML
    private ComboBox<String> cbTipo;

    @FXML
    private TableView<MaterialBibliografico> tblMateriales;
    @FXML
    private TableColumn<?, ?> colCodigo;

    @FXML
    private TableColumn<?, ?> colTitulo;

    @FXML
    private TableColumn<?, ?> colTipo;

    @FXML
    private TableColumn<?, ?> colResultado;

    @FXML
    private final MaterialRepository repository =
            new MaterialRepository();
    @FXML
    private ObservableList<MaterialBibliografico> listaMateriales;

    @FXML
    public void initialize() {

        cbTipo.getItems().addAll(
                "Libro",
                "Revista"
        );


        System.out.println(tblMateriales);

    //    colCodigo.setCellValueFactory(
      //          new PropertyValueFactory<>("codigo"));

    //    colTitulo.setCellValueFactory(
        //        new PropertyValueFactory<>("titulo"));

       // cargarDatos();

    }




    private void cargarDatos() {

        listaMateriales =
                FXCollections.observableArrayList();

        System.out.println("Lista creada");

    }

    @FXML
    private void nuevo() {

        System.out.println("Nuevo");

    }

    @FXML
    private void guardar() {

        System.out.println("Guardar");

    }

    @FXML
    private void cancelar() {

        System.out.println("Cancelar");

    }

    @FXML
    private void eliminar() {

        System.out.println("Eliminar");

    }
}