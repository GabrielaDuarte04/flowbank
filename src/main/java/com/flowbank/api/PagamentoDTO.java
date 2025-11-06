package com.flowbank.api;

public class PagamentoDTO {
    private Long idOrigem;
    private Long idDestino;
    private Double valor;

    public Long getIdOrigem() { return idOrigem; }
    public Long getIdDestino() { return idDestino; }
    public Double getValor() { return valor; }

    public void setIdOrigem(Long idOrigem) { this.idOrigem = idOrigem; }
    public void setIdDestino(Long idDestino) { this.idDestino = idDestino; }
    public void setValor(Double valor) { this.valor = valor; }
}
