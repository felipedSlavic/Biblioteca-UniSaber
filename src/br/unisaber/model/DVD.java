package br.unisaber.model;

public class DVD extends Item{
    private String diretor;
    private int duracaoMinutos;

    public DVD(String titulo, int anoPublicacao, String diretor, int duracaoMinutos) {
        super(titulo, anoPublicacao);
        this.diretor = diretor;
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 0;
    }
    
}
