package com.pequena_sereia;

public abstract class ItemMagico extends Aquatico{

    
    @Override
    public String toString() {
        return "Ser mágico"+ super.toString();
    }
    public ItemMagico(Salinidade tipo, Poder poder) {
        super(tipo);
        this.poder=poder;
    }
    private Poder poder;
    private String tipoDePoder;
    private int nivelDeMagia;
    private int mana;
    
    
    
    public String getTipoDePoder() {
        return tipoDePoder;
    }
    public void setTipoDePoder(String tipoDePoder) {
        this.tipoDePoder = tipoDePoder;
    }
    public int getNivelDeMagia() {
        return nivelDeMagia;
    }
    public void setNivelDeMagia(int nivelDeMagia) {
        this.nivelDeMagia = nivelDeMagia;
    }
    public int getMana() {
        return mana;
    }
    public void setMana(int mana) {
        this.mana = mana;
    }
    public Poder getPoder() {
        return poder;
    }

    public void setPoder(Poder poder) {
        this.poder = poder;
    }
}
