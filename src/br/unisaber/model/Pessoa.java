package br.unisaber.model;

public abstract class Pessoa {
    private int id;
    private String nome;
    private long cpf;
    private String email;
    private String dataNasc;

    public Pessoa(int id, String nome, long cpf, String email, String dataNasc) {
        this.id = id;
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

