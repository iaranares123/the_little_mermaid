package com.pequena_sereia;

public abstract class Aquatico extends Ser{
    private double profundidadeMaxima;
    private String nadadeira;
    private boolean podeSair;
    private Salinidade tipo;


    public Aquatico (Salinidade tipo)
    {
        this.tipo=tipo;
    }

    public double getProfundidadeMaxima() {
        return profundidadeMaxima;
    }

    public void setProfundidadeMaxima(double profundidadeMaxima) {
        this.profundidadeMaxima = profundidadeMaxima;
    }

    public String getNadadeira() {
        return nadadeira;
    }

    public void setNadadeira(String nadadeira) {
        this.nadadeira = nadadeira;
    }

    public boolean isPodeSair() {
        return podeSair;
    }

    public void setPodeSair(boolean podeSair) {
        this.podeSair = podeSair;
    }

    public Salinidade getTipo() {
        return tipo;
    }

    public void setTipo(Salinidade tipo) {
        this.tipo = tipo;
    }

    
}
