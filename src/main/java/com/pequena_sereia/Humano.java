package com.pequena_sereia;

public class Humano extends Mamifero{
    
    @Override
    public String toString() {
        return super.toString() + "\n Humano: \n profissao=" + profissao + "\n lingua=" + lingua;
    }

    @Override
    public void comer() {
        System.out.println("Alimentação Onivora");
    }

    @Override
    public void locomover() {
        System.out.println("Andando");
    }

    @Override
    public void respirar() {
        System.out.println("Pelos pulmões");
    }

    private int inteligencia;
    private String profissao;
    private String lingua;
   
    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public String getLingua() {
        return lingua;
    }

    public void setLingua(String lingua) {
        this.lingua = lingua;
    }
    
}
