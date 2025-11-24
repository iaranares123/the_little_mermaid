package com.pequena_sereia;

public class Terrestre extends Reino{
    private boolean possuiExercito;
    private int numeroDeCidades;
    @Override
    public String toString() {
        return "Terrestre" + super.toString();
    }
    public boolean isPossuiExercito() {
        return possuiExercito;
    }
    public void setPossuiExercito(boolean possuiExercito) {
        this.possuiExercito = possuiExercito;
    }
    public int getNumeroDeCidades() {
        return numeroDeCidades;
    }
    public void setNumeroDeCidades(int numeroDeCidades) {
        this.numeroDeCidades = numeroDeCidades;
    }
    
}
