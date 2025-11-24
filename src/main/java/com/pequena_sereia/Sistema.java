package com.pequena_sereia;

public abstract class Sistema {
    private String nome;
    private String funcao;
    
    public abstract boolean ativo(int tempo);
    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getFuncao() {
        return funcao;
    }
    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }
}
