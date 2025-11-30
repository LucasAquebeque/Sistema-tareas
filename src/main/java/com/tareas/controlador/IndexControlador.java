package com.tareas.controlador;

import com.tareas.modelo.Tarea;
import com.tareas.servicio.TareaServicio;
import javafx.beans.Observable;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class IndexControlador implements Initializable {
    private static final Logger logger = LoggerFactory.getLogger(IndexControlador.class);
    @Autowired
    private TareaServicio tareaServicio;
    private Long idTareaInterno;
    @FXML
    private TableView<Tarea> tareaTabla;
    @FXML
    private TableColumn<Tarea, Long> idTareaColumna;
    @FXML
    private TableColumn<Tarea, String> tareaColumna;
    @FXML
    private TableColumn<Tarea, String> responsableColumna;
    @FXML
    private TableColumn<Tarea, String> estatusColumna;

    private final ObservableList<Tarea> tareaList = FXCollections.observableArrayList();

    @FXML
    private TextField tareaTexto;
    @FXML
    private TextField responsableTexto;
    @FXML
    private TextField estatusTexto;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tareaTabla.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        configurarColumnas();
        listarTareas();
    }

    private void configurarColumnas(){
        idTareaColumna.setCellValueFactory(new PropertyValueFactory<>("id"));
        tareaColumna.setCellValueFactory(new PropertyValueFactory<>("nombreTarea"));
        responsableColumna.setCellValueFactory(new PropertyValueFactory<>("responsable"));
        estatusColumna.setCellValueFactory(new PropertyValueFactory<>("status"));

    }
    private void listarTareas(){
        tareaList.clear();
        tareaList.addAll(tareaServicio.listarTareas());
        tareaTabla.setItems(tareaList);
    }
    public void agregarTarea(){
        if (tareaTexto.getText().isEmpty()){
            mostrarMensaje("Error de validacion", "Debe proporcionar una tarea");
            tareaTexto.requestFocus();
            return;
        }
        else {
            var tarea = new Tarea();
            recolectarDatosFormulario(tarea);
            tarea.setId(null);
            tareaServicio.guardarTarea(tarea);
            mostrarMensaje("Informacion","Tarea agregada");
            limpiarFormulario();
            listarTareas();
        }
    }
    public void limpiarFormulario(){
        idTareaInterno = null;
        tareaTexto.clear();
        responsableTexto.clear();
        estatusTexto.clear();
    }
    private void recolectarDatosFormulario(Tarea tarea){
        if (idTareaInterno != null)
            tarea.setId(idTareaInterno);
        tarea.setNombreTarea(tareaTexto.getText());
        tarea.setResponsable(responsableTexto.getText());
        tarea.setStatus(estatusTexto.getText());
    }
    public void mostrarMensaje(String titulo, String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();

    }
    public void cargarTareaFormulario(){
        var tarea = tareaTabla.getSelectionModel().getSelectedItem();
        if(tarea != null){
            this.idTareaInterno = tarea.getId();
            tareaTexto.setText(tarea.getNombreTarea());
            responsableTexto.setText(tarea.getResponsable());
            estatusTexto.setText(tarea.getStatus());
        }
    }
    public void modificarTarea(){
        if (idTareaInterno == null){
            mostrarMensaje("Informacion","Debe seleccionar una tarea");
            return;
        }
        if (tareaTexto.getText().isEmpty()){
            mostrarMensaje("Error Validacion","Debe proporcionar una tarea");
            tareaTexto.requestFocus();
            return;
        }
        var tarea = new Tarea();
        recolectarDatosFormulario(tarea);
        tareaServicio.guardarTarea(tarea);
        mostrarMensaje("Informacion","Tarea Modificada");
        limpiarFormulario();
        listarTareas();
    }
    public void eliminarTarea(){
        if (idTareaInterno == null){
            mostrarMensaje("Informacion","Debe seleccionar una tarea");
            return;
        }
        var tarea = new Tarea();
        recolectarDatosFormulario(tarea);
        tareaServicio.eliminarTarea(tarea);
        mostrarMensaje("Informacion","Tarea Eliminada");
        limpiarFormulario();
        listarTareas();
    }

}
