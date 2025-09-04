package com.exercicio.clientes;

public class Cliente {
    private String cpf;
    private String nome;
    private String fone;

    // Construtor
    public Cliente(String cpf, String nome, String fone) {
        this.cpf = cpf;
        this.nome = nome;
        this.fone = fone;
    }

    // Getters e Setters
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getFone() { return fone; }
    public void setFone(String fone) { this.fone = fone; }
}
