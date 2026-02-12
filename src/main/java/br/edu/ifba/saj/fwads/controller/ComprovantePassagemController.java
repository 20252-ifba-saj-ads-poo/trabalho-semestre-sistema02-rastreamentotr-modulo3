package br.edu.ifba.saj.fwads.controller;

import br.edu.ifba.saj.fwads.model.Passagem;
import br.edu.ifba.saj.fwads.model.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ComprovantePassagemController {
    @FXML
    private Label lblLinha;
    @FXML
    private Label lblNomePassageiro;
    @FXML
    private Label lblCPF;
    @FXML
    private Label lblValorPassagem;
    @FXML
    private Label lblEmpresa;
    @FXML
    private Label lblCodigoVerificacao;
    @FXML
    private Label lblHorarioSaida;
    @FXML
    private Label lblHorarioChegada;
    @FXML
    private Label lblLocalEmbarque;
    @FXML
    private Label lblLocalDesembarque;
    @FXML
    private Label lblVeiculo;
    @FXML
    private Label lblTelefoneSAC;
    @FXML
    private Label lblNumeroApolice;
    @FXML
    private Label lblStatusRastreamento;

    private Passagem passagem;

    @FXML
    private void initialize() {
        // Criar uma passagem de exemplo com usuário padrão
        Usuario usuarioExemplo = new Usuario("João Silva", "joao@email.com", "123.456.789-10");
        this.passagem = new Passagem("PASS-001", "Santo Antônio de Jesus", "Salvador", "2025-02-15", 45.50, usuarioExemplo);
        carregarDados();
    }

    private void carregarDados() {
        if (passagem != null && passagem.getUsuario() != null) {
            lblLinha.setText(passagem.getOrigem() + " — " + passagem.getDestino());
            lblNomePassageiro.setText(passagem.getUsuario().getNome());
            lblCPF.setText(passagem.getUsuario().getCpf());
            lblValorPassagem.setText(String.format("R$ %.2f", passagem.getPreco()));
            lblEmpresa.setText(passagem.getEmpresaResponsavel());
            lblCodigoVerificacao.setText(passagem.getCodigoVerificacao());
            lblHorarioSaida.setText(passagem.getHorarioSaidaPrevisto());
            lblHorarioChegada.setText(passagem.getHorarioChegadaEstimado());
            lblLocalEmbarque.setText(passagem.getLocalEmbarque());
            lblLocalDesembarque.setText(passagem.getLocalDesembarque());
            lblVeiculo.setText(passagem.getVeiculo());
            lblTelefoneSAC.setText(passagem.getTelefoneSAC());
            lblNumeroApolice.setText(passagem.getNumeroApolice());
            lblStatusRastreamento.setText(passagem.getStatusRastreamento() + " (O usuário pode compartilhar este trajeto)");
        }
    }

    public void setPassagem(Passagem passagem) {
        this.passagem = passagem;
        carregarDados();
    }
}
