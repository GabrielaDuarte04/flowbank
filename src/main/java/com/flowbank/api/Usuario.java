package com.flowbank.api;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String cpf;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate nascimento;

    @OneToOne
    @JoinColumn(name = "conta_id") // referência para Conta
    private Conta conta;

    // getters e setters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getCpf() { return cpf; }
    public LocalDate getNascimento() { return nascimento; }
    public Conta getConta() { return conta; }

    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public void setNascimento(LocalDate nascimento) { this.nascimento = nascimento; }
    public void setConta(Conta conta) { this.conta = conta; }
}