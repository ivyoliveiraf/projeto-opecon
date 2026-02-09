package com.sgp.modelo;

public class Pessoa{

    //Caracteristica/tipo/apelido
    private String nome; //Atributo privado tipo String
    private int idade;

    //Construtor da classe Pessoa
    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;

    }
    //Construtor vazio
    public Pessoa(){
        this.nome = "Ivy";
        this.idade = 15;
    }
}