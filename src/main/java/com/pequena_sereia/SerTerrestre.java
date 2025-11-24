package com.pequena_sereia;

public abstract class SerTerrestre extends Ser{
    private double velocidade;
    private int patas;
    private boolean pelo;
    
    public double getVelocidade() {
        return velocidade;
    }
    public void setVelocidade(double velocidade) {
        this.velocidade = velocidade;
    }
    public int getPatas() {
        return patas;
    }
    public void setPatas(int patas) {
        this.patas = patas;
    }
    public boolean isPelo() {
        return pelo;
    }
    public void setPelo(boolean pelo) {
        this.pelo = pelo;
    }
    
}
