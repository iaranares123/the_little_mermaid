package com.pequena_sereia;

public class Aves extends SerTerrestre {
    
    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    @Override
    public void comer() {}

    private double envergadura;
    private boolean ninho;
    private String pena;
    private String bico;
    public double getEnvergadura() {
        return envergadura;
    }

    public void setEnvergadura(double envergadura) {
        this.envergadura = envergadura;
    }

    public boolean isNinho() {
        return ninho;
    }

    public void setNinho(boolean ninho) {
        this.ninho = ninho;
    }

    public String getPena() {
        return pena;
    }

    public void setPena(String pena) {
        this.pena = pena;
    }

    public String getBico() {
        return bico;
    }

    public void setBico(String bico) {
        this.bico = bico;
    }
    

}
