package br.com.projeto.lomboktest;

public class Lombok {

    public static void main(String[] args) {

        Produto p = new Produto();

        p.setNome("Notebook");
        p.setValor(3500.0);

        System.out.println(p.getNome());
        System.out.println(p.getValor());
    }
}