package com.pequena_sereia;

public abstract class Ser implements Habito{
    private String especie;
    private String nome;
    private int idade;
    private double tamanho;
    private Objeto objetos;
    private Sistema sistemas;
    private Reino reino;    
    
    public String getEspecie() {
        return especie;
    }

    @Override
    public String toString() {
        return "\n nome=" + nome + "\n objetos=" + objetos + "\n sistemas=" + sistemas;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public double getTamanho() {
        return tamanho;
    }
    public void setTamanho(double tamanho) {
        this.tamanho = tamanho;
    }
    public Objeto getObjetos() {
        return objetos;
    }
    public void setObjetos(Objeto objetos) {
        this.objetos = objetos;
    }
    public Sistema getSistemas() {
        return sistemas;
    }
    public void setSistemas(Sistema sistemas) {
        this.sistemas = sistemas;
    }

    public Reino getReino() {
        return reino;
    }

    public void setReino(Reino reino) {
        this.reino = reino;
    }
    
}
