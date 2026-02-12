package br.edu.ifba.saj.fwads.controller;

import br.edu.ifba.saj.fwads.Biblioteca;
import br.edu.ifba.saj.fwads.model.Usuario;
import br.edu.ifba.saj.fwads.model.Passagem;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.util.StringConverter;

public class CadPassagemController {
    @FXML
    private TextField txNumero;
    @FXML
    private TextField txOrigem;
    @FXML
    private TextField txDestino;
    @FXML
    private TextField txDataPartida;
    @FXML
    private TextField txPreco;
    @FXML
    private ChoiceBox<Usuario> slUsuario;

    @FXML
    void salvarPassagem(ActionEvent event) {
        Passagem novaPassagem = new Passagem(txNumero.getText(),
                    txOrigem.getText(), 
                    txDestino.getText(),
                    txDataPartida.getText(),
                    Double.parseDouble(txPreco.getText()),
                    slUsuario.getSelectionModel().getSelectedItem());
        new Alert(AlertType.INFORMATION, 
        "Cadastrando Passagem(Fake):"+novaPassagem.toString()).showAndWait();
        limparTela();
      

    }

    @FXML 
    private void initialize() {
        slUsuario.setConverter(new StringConverter<Usuario>() {
            @Override
            public String toString(Usuario obj) {
                if (obj != null) {
                    return obj.getEmail() + ":" + obj.getNome();
                }
                return "";
            }

            @Override
            public Usuario fromString(String stringUsuario) {
                return Biblioteca.listaUsuarios
                    .stream()
                    .filter(usuario -> stringUsuario.equals(usuario.getEmail() + ":" + usuario.getNome()))
                    .findAny()
                    .orElse(null);                
            }
        });
        
        carregarListaUsuarios();
    }

    @FXML
    private void limparTela() {
        txNumero.setText("");
        txOrigem.setText("");
        txDestino.setText("");
        txDataPartida.setText("");
        txPreco.setText("");
        slUsuario.setSelectionModel(null);
    }

    private void carregarListaUsuarios() {
        slUsuario.setItems(Biblioteca.listaUsuarios);
    }

}
