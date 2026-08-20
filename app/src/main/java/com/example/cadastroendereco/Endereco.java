package com.example.cadastroendereco;

public class Endereco {
    private int id;
    private String rua;
    private String cep;
    private String cidade;
    private String uf;
    private String complemento;

    public Endereco(int id, String rua, String cep, String cidade, String uf, String complemento) {
        this.id = id;
        this.rua = rua;
        this.cep = cep;
        this.cidade = cidade;
        this.uf = uf;
        this.complemento = complemento;
    }

    public int getId() { return id; }
    public String getRua() { return rua; }
    public String getCep() { return cep; }
    public String getCidade() { return cidade; }
    public String getUf() { return uf; }
    public String getComplemento() { return complemento; }
}