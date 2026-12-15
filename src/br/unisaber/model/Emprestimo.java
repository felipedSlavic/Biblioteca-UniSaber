package br.unisaber.model;

public class Emprestimo {
    private static int contador;
    private int numero;
    private Usuario usuario;
    private Item item;
    private String dataEmprestimo;
    private boolean ativo;
    private Bibliotecario bibliotecario;


    public Emprestimo(Usuario usuario, Item item, String dataEmprestimo, Bibliotecario bibliotecario) {
        contador++;
        this.numero = contador;
        this.usuario = usuario;
        this.item = item;
        this.dataEmprestimo = dataEmprestimo;
        ativo = true;
        this.bibliotecario = bibliotecario;
    }

    public void registrarDevolucao(){
      ativo = false;
    }

    public String getDados(){
        return "Nome do Usuario  - " + usuario.getNome() + "- Nome do Item " + item.getTitulo();

    }

    public int getNumero() {
        return numero;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Item getItem() {
        return item;
    }

    public String getDataEmprestimo() {
        return dataEmprestimo;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
