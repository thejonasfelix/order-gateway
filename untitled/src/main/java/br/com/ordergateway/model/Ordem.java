package br.com.ordergateway.model;

public class Ordem {
    private Integer id;
    private String codigoAtivo;
    private Integer quantidade;
    private Double preco;
    private String tipoOrdem;

    public Ordem(Integer id, String codigoAtivo, Integer quantidade, Double preco, String tipoOrdem) {
        this.id = id;
        this.codigoAtivo = codigoAtivo;
        this.quantidade = quantidade;
        this.preco = preco;
        this.tipoOrdem = tipoOrdem;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoAtivo() {
        return codigoAtivo;
    }

    public void setCodigoAtivo(String codigoAtivo) {
        this.codigoAtivo = codigoAtivo;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getTipoOrdem() {
        return tipoOrdem;
    }

    public void setTipoOrdem(String tipoOrdem) {
        this.tipoOrdem = tipoOrdem;
    }

    public double calcularValorTotal() {
        return this.quantidade * this.preco;
    }

    public String exibirResumo() {
        return String.format("ID: %d | Ativo: %s | Qtd: %d | Preço: R$ %.2f | Tipo: %s | Total: R$ %.2f",
                id, codigoAtivo, quantidade, preco, tipoOrdem, calcularValorTotal());
    }
}
