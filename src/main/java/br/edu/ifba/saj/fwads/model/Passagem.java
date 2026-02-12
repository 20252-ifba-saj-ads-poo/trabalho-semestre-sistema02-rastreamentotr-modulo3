package br.edu.ifba.saj.fwads.model;

public class Passagem {
    private String numero;
    private String origem;
    private String destino;
    private String dataPartida;
    private double preco;
    private Usuario usuario;
    private String empresaResponsavel;
    private String codigoVerificacao;
    private String horarioSaidaPrevisto;
    private String horarioChegadaEstimado;
    private String localEmbarque;
    private String localDesembarque;
    private String veiculo;
    private String telefoneSAC;
    private String numeroApolice;
    private String statusRastreamento;

    public Passagem(String numero, String origem, String destino, String dataPartida, double preco, Usuario usuario) {
        this.numero = numero;
        this.origem = origem;
        this.destino = destino;
        this.dataPartida = dataPartida;
        this.preco = preco;
        this.usuario = usuario;
        this.empresaResponsavel = "TransPass Transportes";
        this.codigoVerificacao = "ID-" + numero;
        this.horarioSaidaPrevisto = "00:00h";
        this.horarioChegadaEstimado = "00:00h";
        this.localEmbarque = "Terminal Rodoviário de Santo Antônio de Jesus";
        this.localDesembarque = "Terminal Rodoviário de Salvador";
        this.veiculo = "ABC-1234 / Linha 001";
        this.telefoneSAC = "(75) 3632-1234";
        this.numeroApolice = "POL-001234567890";
        this.statusRastreamento = "Ativado";
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getDataPartida() {
        return dataPartida;
    }

    public void setDataPartida(String dataPartida) {
        this.dataPartida = dataPartida;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getEmpresaResponsavel() {
        return empresaResponsavel;
    }

    public void setEmpresaResponsavel(String empresaResponsavel) {
        this.empresaResponsavel = empresaResponsavel;
    }

    public String getCodigoVerificacao() {
        return codigoVerificacao;
    }

    public void setCodigoVerificacao(String codigoVerificacao) {
        this.codigoVerificacao = codigoVerificacao;
    }

    public String getHorarioSaidaPrevisto() {
        return horarioSaidaPrevisto;
    }

    public void setHorarioSaidaPrevisto(String horarioSaidaPrevisto) {
        this.horarioSaidaPrevisto = horarioSaidaPrevisto;
    }

    public String getHorarioChegadaEstimado() {
        return horarioChegadaEstimado;
    }

    public void setHorarioChegadaEstimado(String horarioChegadaEstimado) {
        this.horarioChegadaEstimado = horarioChegadaEstimado;
    }

    public String getLocalEmbarque() {
        return localEmbarque;
    }

    public void setLocalEmbarque(String localEmbarque) {
        this.localEmbarque = localEmbarque;
    }

    public String getLocalDesembarque() {
        return localDesembarque;
    }

    public void setLocalDesembarque(String localDesembarque) {
        this.localDesembarque = localDesembarque;
    }

    public String getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(String veiculo) {
        this.veiculo = veiculo;
    }

    public String getTelefoneSAC() {
        return telefoneSAC;
    }

    public void setTelefoneSAC(String telefoneSAC) {
        this.telefoneSAC = telefoneSAC;
    }

    public String getNumeroApolice() {
        return numeroApolice;
    }

    public void setNumeroApolice(String numeroApolice) {
        this.numeroApolice = numeroApolice;
    }

    public String getStatusRastreamento() {
        return statusRastreamento;
    }

    public void setStatusRastreamento(String statusRastreamento) {
        this.statusRastreamento = statusRastreamento;
    }

    @Override
    public String toString() {
        return "Passagem [numero=" + numero + ", origem=" + origem + ", destino=" + destino 
                + ", dataPartida=" + dataPartida + ", preco=" + preco + ", usuario=" + usuario + "]";
    }
}
