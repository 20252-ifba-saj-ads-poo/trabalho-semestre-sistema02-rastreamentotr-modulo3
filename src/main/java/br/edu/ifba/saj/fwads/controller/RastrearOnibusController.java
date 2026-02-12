package br.edu.ifba.saj.fwads.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class RastrearOnibusController {
    @FXML
    private Label lblRota;
    @FXML
    private Label lblLocalizacao;
    @FXML
    private Label lblProxParada;
    @FXML
    private Label lblVeiculoInfo;

    @FXML
    private void initialize() {
        carregarDados();
    }

    private void carregarDados() {
        lblRota.setText("Rota: Santo Antônio de Jesus → Salvador");
        lblLocalizacao.setText("Localização Atual: Rodovia BA-001, KM 15");
        lblProxParada.setText("Próxima Parada: Feira de Santana (Estimado em 45 min)");
        lblVeiculoInfo.setText("Veículo: ABC-1234 | Linha 001 | Capacidade: 45 pessoas | Ocupação: 32 pessoas");
    }
}
