package com.pequena_sereia;

public class Polvo extends ItemMagico{

    
    @Override
    public String toString() {
        return super.toString() + "Polvo: \n camuflagem=" + camuflagem;
    }

    public Polvo(Salinidade tipo, Poder poder) {
        super(tipo, poder);
    }

    @Override
    public void comer() {}

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    private int inteligencia;
    private int tamanhoTentaculos;
    private String camuflagem;
   
    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public int getTamanhoTentaculos() {
        return tamanhoTentaculos;
    }

    public void setTamanhoTentaculos(int tamanhoTentaculos) {
        this.tamanhoTentaculos = tamanhoTentaculos;
    }

    public String getCamuflagem() {
        return camuflagem;
    }

    public void setCamuflagem(String camuflagem) {
        this.camuflagem = camuflagem;
    }


}
