package br.unisaber.model;

public abstract class Item {
    private static int total;
    private int codigo;
    private String titulo;
    private int anoPublicacao;
    private boolean disponivel;

    public Item(int codigo, String titulo, int anoPublicacao, boolean disponivel) {
        total++;
        this.codigo = total;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public abstract double calcularPrazoDevolucao();

    public String getDados(){
        return "Titulo - " + titulo;
    }
}
