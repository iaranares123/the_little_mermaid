package com.pequena_sereia;

public class NaoHumano extends Mamifero{

    @Override
    public void comer() {}

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    private int forcaFisica;
    private String especie;
    private String tipoDeReproducao;
   
    public int getForcaFisica() {
        return forcaFisica;
    }

    public void setForcaFisica(int forcaFisica) {
        this.forcaFisica = forcaFisica;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getTipoDeReproducao() {
        return tipoDeReproducao;
    }

    public void setTipoDeReproducao(String tipoDeReproducao) {
        this.tipoDeReproducao = tipoDeReproducao;
    }
    
}
