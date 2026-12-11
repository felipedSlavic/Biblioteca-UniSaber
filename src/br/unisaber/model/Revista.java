package br.unisaber.model;

public class Revista extends Item{
    private String editora;
    private int volume;

    public Revista(int codigo, String titulo, int anoPublicacao, boolean disponivel, String editora, int volume) {
        super(codigo, titulo, anoPublicacao, disponivel);
        this.editora = editora;
        this.volume = volume;
    }


    public String getEditora() {
        return editora;
    }

    public int getVolume() {
        return volume;
    }

    @Override
    public double calcularPrazoDevolucao() {
        return 0;
    }


}
