package com.pequena_sereia;

public abstract class Mamifero extends SerTerrestre{
    private String corDoPelo;
    private String dieta;
    private boolean gestacao;
    private double temperaturaCorporal;
    
    public String getCorDoPelo() {
        return corDoPelo;
    }
    public void setCorDoPelo(String corDoPelo) {
        this.corDoPelo = corDoPelo;
    }
    public String getDieta() {
        return dieta;
    }
    public void setDieta(String dieta) {
        this.dieta = dieta;
    }
    public boolean isGestacao() {
        return gestacao;
    }
    public void setGestacao(boolean gestacao) {
        this.gestacao = gestacao;
    }
    public double getTemperaturaCorporal() {
        return temperaturaCorporal;
    }
    public void setTemperaturaCorporal(double temperaturaCorporal) {
        this.temperaturaCorporal = temperaturaCorporal;
    }
    
}
