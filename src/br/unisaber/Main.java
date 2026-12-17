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
                case 1 -> cadastrarUsuario();
                case 2 -> cadastrarItem();


            }

        } while (opcao != 7);

    }

    private static void cadastrarItem() {
        String titulo = "", tipo;
        int anoPublicacao;

        System.out.println();
        System.out.println("## Cadastro De Item");
        System.out.println();
        System.out.print("Digite o Tipo do Item (Livro/Revista/DVD) -->  ");
        tipo = sc.next();

        System.out.print("Digite o Título do Item -->  ");
        titulo = sc.nextLine();

        Item item = pesquisarItem(titulo);

        if (item != null){
            System.out.println("Esse item ja está cadastrado !!");
        }else {

            System.out.print("Ano de Publicação -->");
            anoPublicacao = sc.nextInt();

            switch (tipo.toLowerCase()){
                case "livro" :
                    System.out.print("Autor -->");
                    String autor = sc.nextLine();
                    System.out.print("Número de Páginas -->");
                   int numPag = sc.nextInt();

                   if (indexItem < itens.length){
                       item = new Livro(titulo,anoPublicacao,tipo,autor,numPag);
                       itens[indexItem] = item;
                       indexItem++;
                   }
                   break;

            }
        }
    }

    private static Item pesquisarItem(String titulo) {
        for (int i = 0; i < indexUsuario; i++) {
            if (itens[i].getTitulo().trim().equalsIgnoreCase(titulo)){
                return itens[i];
            }
        }

        return null; // exceção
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
        return null; // lançar exceção
    }
}
