package br.unisaber.model;

public class Emprestimo {
    private static int numero;
    private Usuario usuario;
    private Item item;
    private String dataEmprestimo;
    private boolean ativo;


    public Emprestimo(Usuario usuario, Item item, String dataEmprestimo) {
        numero++;
        this.usuario = usuario;
        this.item = item;
        this.dataEmprestimo = dataEmprestimo;
        ativo = true;
    }

    public boolean regitsrarDevolucao(){
        return ativo = false;
    }

    public String getDados(){
        return "Nome do Usuario  - " + usuario.getNome() + "- Nome do Item " + item.getTitulo();

    }
}
