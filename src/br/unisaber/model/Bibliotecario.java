package br.unisaber.model;

public class Bibliotecario extends Pessoa{
    private String matricula;
    private String turno;

    public Bibliotecario(int id, String nome, long cpf, String email, String dataNasc, String matricula, String turno) {
        super(id, nome, cpf, email, dataNasc);
        this.matricula = matricula;
        this.turno = turno;
    }

    @Override
    public String getDados() {
        return super.getDados() +  " |";
    }

    public String getMatricula() {
        return matricula;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }
}
