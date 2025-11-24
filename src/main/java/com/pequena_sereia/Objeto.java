package com.pequena_sereia;

public abstract class Objeto {
    private String nome;
    private String descricao;
    private String origem;
    private String material;
    
    @Override
    public String toString() {
        return "\n nome=" + nome + "\n origem=" + origem + "\n material=" + material;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public String getOrigem() {
        return origem;
    }
    public void setOrigem(String origem) {
        this.origem = origem;
    }
    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }
}
