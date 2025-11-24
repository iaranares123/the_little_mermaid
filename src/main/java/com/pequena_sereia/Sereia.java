package com.pequena_sereia;

public class Sereia extends ItemMagico{

    public Sereia(Salinidade tipo, Poder poder) 
    {
        super(tipo, poder);
    }

    @Override
    public void comer() {}

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    private String corDoCabelo;
    private String tipoDeCauda;

    public String getCorDoCabelo() {
        return corDoCabelo;
    }

    public void setCorDoCabelo(String corDoCabelo) {
        this.corDoCabelo = corDoCabelo;
    }

    public String getTipoDeCauda() {
        return tipoDeCauda;
    }

    public void setTipoDeCauda(String tipoDeCauda) {
        this.tipoDeCauda = tipoDeCauda;
    }
}
