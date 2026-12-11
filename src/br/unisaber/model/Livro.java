package br.unisaber.model;

public class Livro extends Item {
    private String autor;
    private int numeroPag;

    public Livro(int codigo, String titulo, int anoPublicacao, boolean disponivel, String autor, int numeroPag) {
        super(codigo, titulo, anoPublicacao, disponivel);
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
    public double calcularPrazoDevolucao() {
        return 0;
    }

}
