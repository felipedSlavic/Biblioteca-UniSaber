package br.unisaber.model;

import java.util.Random;

public abstract class Pessoa {
    private static int total;
    private int id;
    private String nome;
    private long cpf;
    private String email;
    private String dataNasc;

    public Pessoa(String nome, long cpf, String email, String dataNasc) {
        total++;
        this.id = total;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.dataNasc = dataNasc;
    }


    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public long getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public String getDataNasc() {
        return dataNasc;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDados(){
        return "| ID - " + id + " Nome - " + nome + " Email - " + email;
    }


}

