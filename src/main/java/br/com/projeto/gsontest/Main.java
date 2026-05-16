package br.com.projeto.gsontest;

import com.google.gson.Gson;

public class Main {

    public static void main(String[] args) {

        Gson gson = new Gson();

        String json = gson.toJson("Curso Maven");

        System.out.println(json);
    }
}