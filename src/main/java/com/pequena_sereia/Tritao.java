package com.pequena_sereia;

public class Tritao extends ItemMagico{

    public Tritao(Salinidade tipo, Poder poder) {
        super(tipo, poder);
    }

    @Override
    public void comer() {
        System.out.println("Algas e vegetais");
    }

    @Override
    public void locomover() {
        System.out.println("Nadando");
    }

    @Override
    public void respirar() {
        System.out.println("Branquias");
    }

    @Override
    public String toString() {
        return "Tritao \n arma=" + arma + "\n marcaReal=" + marcaReal;
    }

    private String arma;
    private String marcaReal;

    public String getArma() {
        return arma;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }

    public String getMarcaReal() {
        return marcaReal;
    }

    public void setMarcaReal(String marcaReal) {
        this.marcaReal = marcaReal;
    }

    
}
