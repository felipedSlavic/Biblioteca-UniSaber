package br.unisaber;

import br.unisaber.model.*;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Usuario usuarios [] = new  Usuario[10];
    static Item itens [] = new Item [10];
    static Bibliotecario bibliotecarios [] = new Bibliotecario[3];
    static Emprestimo emprestimos [] = new Emprestimo[50];
    static int indexItem;
    static int indexUsuario;
    static int indexBibliotecario;
    static int indexEmprestimo;

    public static void main(String[] args) {
        int opcao = 0;
        System.out.println(" ## SEJA BEM VINDO A BIBLIOTECA UNISABER !");
        do {
            System.out.println();
            System.out.println("#### Sistema UniSaber ####");
            System.out.println("""
                    [1] Cadastrar Usuário
                    [2] Cadastrar Item
                    [3] Listar Usuários
                    [4] Listar Itens
                    [5] Realizar Empréstimo
                    [6] Efetuar Devolução
                    [7] Finalizar 
                    """);
            System.out.print("Selecione uma Opção :");
            opcao = sc.nextInt();

            switch (opcao){
                case 1-> cadastrarUsuario();

            }

        } while (opcao != 7);

    }

    private static void cadastrarUsuario() {
        String nome, email, dataNasc;
        long cpf;
        int limiteEmprestimos;

        System.out.println();
        System.out.println("## Cadastro De Usuário");
        System.out.println();
        System.out.print("Digite o CPF do Usuário (Apenas numeros) --> ");
        cpf = sc.nextLong();

        Usuario usuario = pesquisarUsuario(cpf);

        if (usuario != null){
            System.out.println("CPF já cadastrado - Tente outro CPF");
        } else {
            System.out.println();
            System.out.print("Nome --> ");
            nome = sc.nextLine();
            System.out.print("Email --> ");
            email = sc.next();
            System.out.print("Data de Nascimento - Escreva nesse formarto (dd/mm/aa) --> ");
            dataNasc = sc.next();
            System.out.println("Limite de Empréstimos do Usuário --> ");
            limiteEmprestimos = sc.nextInt();


            if (indexUsuario  < usuarios.length){
                usuario = new Usuario(nome,cpf,email,dataNasc,limiteEmprestimos);
                usuarios[indexUsuario] = usuario;
                indexUsuario++;
            }

        }



    }

    private static Usuario pesquisarUsuario(long cpf) {
        for (int i = 0; i < indexUsuario; i++){
            if (usuarios[i].getCpf() == cpf){
                return usuarios[i];
            }
        }
        return null;
    }
}
