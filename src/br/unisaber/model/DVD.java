package br.unisaber.model;

public class DVD extends Item{
    private String diretor;
    private int duracaoMinutos;

    public DVD(int codigo, String titulo, int anoPublicacao, boolean disponivel, String diretor, int duracaoMinutos) {
        super(codigo, titulo, anoPublicacao, disponivel);
        this.diretor = diretor;
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public double calcularPrazoDevolucao() {
        return 0;
    }
    
}
