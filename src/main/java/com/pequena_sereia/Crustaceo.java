package com.pequena_sereia;

public class Crustaceo extends Comuns{

    
    @Override
    public String toString() {
        return "Crustaceo \n numeroDePatas=" + numeroDePatas + "\n carapaca=" + carapaca + "\n tipoDeAntena=" + tipoDeAntena;
    }

    public Crustaceo(Salinidade tipo) {
        super(tipo);
    }

    @Override
    public void comer() {}

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    private int numeroDePatas;
    private boolean carapaca;
    private String tipoDeAntena;
    
    public int getNumeroDePatas() {
        return numeroDePatas;
    }

    public void setNumeroDePatas(int numeroDePatas) {
        this.numeroDePatas = numeroDePatas;
    }

    public boolean isCarapaca() {
        return carapaca;
    }

    public void setCarapaca(boolean carapaca) {
        this.carapaca = carapaca;
    }

    public String getTipoDeAntena() {
        return tipoDeAntena;
    }

    public void setTipoDeAntena(String tipoDeAntena) {
        this.tipoDeAntena = tipoDeAntena;
    }
}
