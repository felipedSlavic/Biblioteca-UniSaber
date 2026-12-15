package br.unisaber.model;

public class Revista extends Item{
    private String editora;
    private int volume;

    public Revista(String titulo, int anoPublicacao,String editora, int volume) {
        super(titulo, anoPublicacao);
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
    public int calcularPrazoDevolucao() {
        return 0;
    }


}
