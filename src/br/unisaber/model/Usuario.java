package br.unisaber.model;

public class Usuario extends Pessoa{
    private  int limiteEmprestimos;
    private static int contadorEmprestimo;
    private static Emprestimo emprestimo [];

    public Usuario(int id, String nome, long cpf, String email, String dataNasc, int limiteEmprestimos){
        super(id, nome, cpf, email, dataNasc);
        this.limiteEmprestimos = limiteEmprestimos;
    }

    @Override
    public String getDados() {
        return super.getDados() + "Numero Emprestimos - " +  contadorEmprestimo + " |";
    }
}
