package com.example.projetoaula1.activities.models;

import java.io.Serializable;

public class Usuario implements Serializable {
    String nome;

    String cpf;

    String endereco;

    String login;

    String senha;

    public Usuario(String nome, String cpf, String endereco, String login, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.login = login;
        this.senha = senha;
    }

    public Usuario (){

    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
