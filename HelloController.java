package com.progettoudaui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {

    //tutti i textfield dove l'utente inserisce i dati
    @FXML
    private TextField campoElettricita;

    @FXML
    private TextField campoGas;

    @FXML
    private TextField campoAcqua;

    @FXML
    private TextField campoTeleriscaldamento;

    @FXML
    private TextField campoTelefonia;


    //la tabella dove viene mostrato tutti gli appartamenti
    @FXML
    private TableView<Appartamento> tabella;

    //le colonne della tabella
    @FXML
    private TableColumn<Appartamento,Double> colElettricita;

    @FXML
    private TableColumn<Appartamento,Double> colGas;

    @FXML
    private TableColumn<Appartamento,Double> colAcqua;

    @FXML
    private TableColumn<Appartamento,Double> colTeleriscaldamento;

    @FXML
    private TableColumn<Appartamento,Double> colTelefonia;

    //
    private final ObservableList<Appartamento> lista =
            FXCollections.observableArrayList();

    private final String path = "dati.bin";

    private final Condominio condominio = new Condominio();

    @FXML
    public void initialize() {

        colElettricita.setCellValueFactory(new PropertyValueFactory<>("elettricita"));

        colGas.setCellValueFactory(new PropertyValueFactory<>("gas"));

        colAcqua.setCellValueFactory(new PropertyValueFactory<>("acqua"));

        colTeleriscaldamento.setCellValueFactory(new PropertyValueFactory<>("teleriscaldamento"));

        colTelefonia.setCellValueFactory(new PropertyValueFactory<>("telefonia"));

        condominio.read(path);

        lista.addAll(condominio.getAppartamenti());

        tabella.setItems(lista);
    }

    @FXML
    private void handleAggiungi(){

        if(!controllo()) return;

        double elettricita = Double.parseDouble(campoElettricita.getText());

        double gas = Double.parseDouble(campoGas.getText());

        double acqua = Double.parseDouble(campoAcqua.getText());

        double teleriscaldamento = Double.parseDouble(campoTeleriscaldamento.getText());

        double telefonia = Double.parseDouble(campoTelefonia.getText());

        Appartamento appartamento = new Appartamento(elettricita,gas,acqua,teleriscaldamento,telefonia);

        lista.add(appartamento);
        condominio.insert(appartamento);
        clearCampi();
    }


    private void clearCampi(){
        campoElettricita.clear();
        campoGas.clear();
        campoAcqua.clear();
        campoTeleriscaldamento.clear();
        campoTelefonia.clear();
    }

    @FXML
    private void handleModifica(){
        Appartamento selezionato = tabella.getSelectionModel().getSelectedItem();

        if (selezionato == null){
            return;
        }
        if(!controllo()) return;
        selezionato.setElettricita(Double.parseDouble(campoElettricita.getText()));

        selezionato.setAcqua(Double.parseDouble(campoAcqua.getText()));

        selezionato.setGas(Double.parseDouble(campoGas.getText()));

        selezionato.setTeleriscaldamento(Double.parseDouble(campoTeleriscaldamento.getText()));

        selezionato.setTelefonia(Double.parseDouble(campoTelefonia.getText()));

        tabella.refresh();


    }

    @FXML
    private void handleElimina(){
        Appartamento selezionato = tabella.getSelectionModel().getSelectedItem();
        if (selezionato == null){
            return;
        }
        lista.remove(selezionato);
    }

    @FXML
    private void handleSalva(){
        condominio.write(path);
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Dati salvati nel file");
        a.show();
    }

    private boolean controllo(){
        if(campoElettricita.getText().isEmpty() || campoGas.getText().isEmpty() || campoAcqua.getText().isEmpty() ||
                campoTeleriscaldamento.getText().isEmpty() || campoTelefonia.getText().isEmpty()){
            Alert a = new Alert(Alert.AlertType.WARNING);
            a.setContentText("Completa i campi!");
            a.show();
            return false;
        }
        return true;
    }

}