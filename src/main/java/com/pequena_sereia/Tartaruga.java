package com.pequena_sereia;

public class Tartaruga extends Comuns{
    public Tartaruga(Salinidade tipo) {
        super(tipo);
    }

    @Override
    public void comer() {}

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}
    
    private String tipoCasco;
    private boolean marinha;
    private int idadeMaxima;
    
    public String getTipoCasco() {
        return tipoCasco;
    }

    public void setTipoCasco(String tipoCasco) {
        this.tipoCasco = tipoCasco;
    }

    public boolean isMarinha() {
        return marinha;
    }

    public void setMarinha(boolean marinha) {
        this.marinha = marinha;
    }

    public int getIdadeMaxima() {
        return idadeMaxima;
    }

    public void setIdadeMaxima(int idadeMaxima) {
        this.idadeMaxima = idadeMaxima;
    }
}
