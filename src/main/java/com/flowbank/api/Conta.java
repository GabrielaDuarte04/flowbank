package com.flowbank.api;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Conta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private String agencia;
    private Double saldo;

     @OneToOne(mappedBy = "conta") // <- indica que Usuario é o dono da relação
    private Usuario usuario;
    
    public Long getId() { return id; }
    public String getNumero() { return numero; }
    public String getAgencia() { return agencia; }
    public Double getSaldo() { return saldo; }
    public Usuario getUsuario() { return usuario; }

    public void setId(Long id) { this.id = id; }
    public void setNumero(String numero) { this.numero = numero; }
    public void setAgencia(String agencia) { this.agencia = agencia; }
    public void setSaldo(Double saldo) { this.saldo = saldo; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}