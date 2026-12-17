package br.unisaber.model;

public abstract class Item {
    private static int total;
    private int codigo;
    private String titulo;
    private int anoPublicacao;
    private boolean disponivel;
    private String tipo;

    public Item(String titulo, int anoPublicacao, String tipo) {
        total++;
        this.codigo = total;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
        this.tipo = tipo;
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

    public String getTipo() {
        return tipo;
    }

    public abstract int calcularPrazoDevolucao();

    public String getDados(){
        return "Titulo - " + titulo;
    }


}
