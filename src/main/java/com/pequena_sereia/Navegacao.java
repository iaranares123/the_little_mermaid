package com.pequena_sereia;

public class Navegacao extends Sistema{
    
    @Override
    public String toString() {
        return "Navegacao ";
    }
    @Override
    public boolean ativo(int tempo) {
        if(tempo>0) return true;
        return false;
    }

    private String embarcacao;
    private String destino;
    private String origem;
   
    public String getEmbarcacao() {
        return embarcacao;
    }
    public void setEmbarcacao(String embarcacao) {
        this.embarcacao = embarcacao;
    }
    public String getDestino() {
        return destino;
    }
    public void setDestino(String destino) {
        this.destino = destino;
    }
    public String getOrigem() {
        return origem;
    }
    public void setOrigem(String origem) {
        this.origem = origem;
    }
}
