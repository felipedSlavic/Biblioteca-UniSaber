package br.unisaber;

import br.unisaber.model.Bibliotecario;
import br.unisaber.model.Pessoa;
import br.unisaber.model.Usuario;

public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Usuario(1,"Paulo",1234576,"paulo@email.com", "10/08/2003",2);
        Pessoa p2 = new Bibliotecario(2,"Joana",1318956,"joana@email.com", "22/03/1983","B01","noite");


        System.out.println(p1.getDados());
        System.out.println(p2.getDados());

    }
}
