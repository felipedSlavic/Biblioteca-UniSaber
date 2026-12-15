package br.unisaber.model;

public class Usuario extends Pessoa{
    private  int limiteEmprestimos;

    public Usuario(String nome, long cpf, String email, String dataNasc, int limiteEmprestimos){
        super( nome, cpf, email, dataNasc);
        this.limiteEmprestimos = limiteEmprestimos;
    }

    @Override
    public String getDados() {
        return super.getDados() + "Limite de Emprestimo  - " + limiteEmprestimos;
    }

    public int getLimiteEmprestimos() {
        return limiteEmprestimos;
    }
}
