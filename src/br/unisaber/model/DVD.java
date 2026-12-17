package br.unisaber.model;

public class DVD extends Item{
    private String diretor;
    private int duracaoMinutos;

    public DVD(String titulo, int anoPublicacao, String diretor, String tipo, int duracaoMinutos) {
        super(titulo, anoPublicacao, tipo);
        this.diretor = diretor;
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 0;
    }
    
}
