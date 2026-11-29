package br.com.ordergateway.model;

public class OrdemGateway extends Ordem{
    private Integer portaEntrada;
    private Double limiteSlippageMaximo;
    private String statusRoteamento;

    public OrdemGateway(Integer id, String codigoAtivo, Integer quantidade, Double preco, String tipoOrdem, Integer portaEntrada, Double limiteSlippageMaximo, String statusRoteamento) {
        super(id, codigoAtivo, quantidade, preco, tipoOrdem);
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
}
