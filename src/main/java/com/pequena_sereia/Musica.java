package com.pequena_sereia;

public class Musica extends Sistema{

    @Override
    public boolean ativo(int tempo) {
       //o nome1 se refere ao nome  da musica e o nome2 ao compositor
       if(tempo>0) return true;
       return false;
    }
    
    private String genero;
    private double duracao;
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public double getDuracao() {
        return duracao;
    }
    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    
}
