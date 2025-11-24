package com.pequena_sereia;

public class ItemHumano extends Objeto{
    private String fabricante;
    private String epoca;
    private String raridade;
    
    @Override
    public String toString() {
        return "Objeto humano " + super.toString();
    }
    public String getFabricante() {
        return fabricante;
    }
    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }
    public String getEpoca() {
        return epoca;
    }
    public void setEpoca(String epoca) {
        this.epoca = epoca;
    }
    public String getRaridade() {
        return raridade;
    }
    public void setRaridade(String raridade) {
        this.raridade = raridade;
    }
    
}
