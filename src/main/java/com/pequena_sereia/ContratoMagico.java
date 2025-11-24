package com.pequena_sereia;

public class ContratoMagico extends Sistema {
    
    private String feitico;
    private String clausula;
    private String preco;
    @Override
    public boolean ativo(int tempo) {
       if (tempo>0) return true;
       return false;
    }
    public String getFeitico() {
        return feitico;
    }
    public void setFeitico(String feitico) {
        this.feitico = feitico;
    }
    public String getClausula() {
        return clausula;
    }
    public void setClausula(String clausula) {
        this.clausula = clausula;
    }
    public String getPreco() {
        return preco;
    }
    public void setPreco(String preco) {
        this.preco = preco;
    }
    @Override
    public String toString() {
        return "ContratoMagico";
    }

    
    
}
