package com.example.projetoaula1.activities;

public class Endereco {
    private String cep, logradouro, bairro, localidade, uf;

    public Endereco(String cep, String logradouro, String bairro, String localidade, String uf) {
        this.cep = cep;
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.localidade = localidade;
        this.uf = uf;
    }

    // Getters
    public String getCep() { return cep; }
    public String getLogradouro() { return logradouro; }
    public String getBairro() { return bairro; }
    public String getLocalidade() { return localidade; }
    public String getUf() { return uf; }

    @Override
    public String toString() {
        return cep + ": " + logradouro + ", " + bairro + " - " + localidade + "/" + uf;
    }
}
