package br.unisaber.model;

public class Livro extends Item {
    private String autor;
    private int numeroPag;

    public Livro(String titulo, int anoPublicacao,String tipo, String autor, int numeroPag) {
        super(titulo, anoPublicacao, tipo);
        this.autor = autor;
        this.numeroPag = numeroPag;
    }

    public String getAutor() {
        return autor;
    }

    public int getNumeroPag() {
        return numeroPag;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 0;
    }

}
