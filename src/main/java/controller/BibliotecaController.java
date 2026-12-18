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
import model.Libro;
import model.Revista;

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
    private TableColumn<MaterialBibliografico, String> colCodigo;

    @FXML
    private TableColumn<MaterialBibliografico, String> colTitulo;

    @FXML
    private TableColumn<MaterialBibliografico, String> colTipo;

    @FXML
    private TableColumn<MaterialBibliografico, String> colResultado;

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


        colCodigo.setCellValueFactory(
                new PropertyValueFactory<>("codigo"));

        colTitulo.setCellValueFactory(
                new PropertyValueFactory<>("titulo"));

        colResultado.setCellValueFactory(cellData ->

                new javafx.beans.property.SimpleStringProperty(

                        cellData.getValue()
                                .obtenerResultado()

                )
        );

        colTipo.setCellValueFactory(data -> {

            if (data.getValue() instanceof Libro) {
                return new javafx.beans.property
                        .SimpleStringProperty("Libro");
            }

            return new javafx.beans.property
                    .SimpleStringProperty("Revista");

        });

        tblMateriales.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs,
                              anterior,
                              seleccionado) -> {

                    if (seleccionado != null) {

                        txtCodigo.setText(
                                seleccionado.getCodigo());

                        txtTitulo.setText(
                                seleccionado.getTitulo());

                        if (seleccionado instanceof Libro) {

                            Libro libro =
                                    (Libro) seleccionado;

                            cbTipo.setValue("Libro");

                            txtPaginas.setText(
                                    String.valueOf(
                                            libro.getPaginas()));

                        } else {

                            Revista revista =
                                    (Revista) seleccionado;

                            cbTipo.setValue(
                                    "Revista");

                            txtEdicion.setText(
                                    String.valueOf(
                                            revista.getNumeroEdicion()));
                        }
                    }
                });

        cargarDatos();


    }


    @FXML
    private void cargarDatos() {

        listaMateriales =
                FXCollections.observableArrayList(
                        repository.getDao().obtenerTodos()
                );

        tblMateriales.setItems(listaMateriales);

        System.out.println(
                "Registros cargados: "
                        + listaMateriales.size()
        );
    }

    @FXML
    private void nuevo() {

        txtCodigo.clear();

        txtTitulo.clear();

        txtPaginas.clear();

        txtEdicion.clear();

        cbTipo.setValue(null);

    }

    @FXML
    private void guardar() {

        try {

            MaterialBibliografico material;

            if (cbTipo.getValue().equals("Libro")) {

                material = new Libro(
                        0,
                        txtCodigo.getText(),
                        txtTitulo.getText(),
                        Integer.parseInt(
                                txtPaginas.getText())
                );

            } else {

                material = new Revista(
                        0,
                        txtCodigo.getText(),
                        txtTitulo.getText(),
                        Integer.parseInt(
                                txtEdicion.getText())
                );

            }

            repository.getDao()
                    .insertar(material);

            cargarDatos();

            nuevo();

            System.out.println("Registro guardado");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    @FXML
    private void cancelar() {

        nuevo();

    }

    @FXML
    private void eliminar() {

        MaterialBibliografico seleccionado =
                tblMateriales.getSelectionModel()
                        .getSelectedItem();

        if (seleccionado == null) {

            System.out.println(
                    "Seleccione un registro"
            );

            return;
        }

        repository.getDao()
                .eliminar(
                        seleccionado.getId()
                );

        cargarDatos();

        nuevo();

        System.out.println(
                "Registro eliminado"
        );

    }
}