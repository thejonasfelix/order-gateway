package br.com.ordergateway.model;

public class OrdemGateway extends Ordem{
    private Integer portaEntrada;
    private Double limiteSlippageMaximo;
    private String statusRoteamento;

    public OrdemGateway() {
        super();
    }

    public OrdemGateway(String codigoAtivo, Integer quantidade, Double preco, String tipoOrdem, Integer portaEntrada, Double limiteSlippageMaximo, String statusRoteamento) {
        super(codigoAtivo, quantidade, preco, tipoOrdem);
        this.portaEntrada = portaEntrada;
        this.limiteSlippageMaximo = limiteSlippageMaximo;
        this.statusRoteamento = statusRoteamento;
    }

    public Integer getPortaEntrada() {
        return portaEntrada;
    }

    public void setPortaEntrada(Integer portaEntrada) {
        this.portaEntrada = portaEntrada;
    }

    public Double getLimiteSlippageMaximo() {
        return limiteSlippageMaximo;
    }

    public void setLimiteSlippageMaximo(Double limiteSlippageMaximo) {
        this.limiteSlippageMaximo = limiteSlippageMaximo;
    }

    public String getStatusRoteamento() {
        return statusRoteamento;
    }

    public void setStatusRoteamento(String statusRoteamento) {
        this.statusRoteamento = statusRoteamento;
    }

    public boolean validarSlippage(Double precoExecucao) {
        Double diferenca = Math.abs(precoExecucao - getPreco());
        return diferenca <= limiteSlippageMaximo;
    }

    public void atualizarStatus(String novoStatus) {
        this.statusRoteamento = novoStatus;
    }

    @Override
    public String exibirResumo() {
        return String.format("%s | Porta: %d | Slippage Máx: %.2f | Status: %s",
                super.exibirResumo(), portaEntrada, limiteSlippageMaximo, statusRoteamento);
    }
}
