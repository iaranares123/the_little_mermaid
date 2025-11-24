package com.pequena_sereia;

import java.util.ArrayList;

public abstract class Reino {
    private String nome;
    private String governante;
    private int populacao;
    private String tipoGoverno;
    private boolean emGuerra;
    private ArrayList <Ser> seres = new ArrayList<>();

    @Override
    public String toString() {
        return " nome=" + nome + " \n governante=" + governante + "\n tipoGoverno=" + tipoGoverno + "\n emGuerra="
                + emGuerra;
    }

    public void declararGuerra(String reinoAlvo){}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGovernante() {
        return governante;
    }

    public void setGovernante(String governante) {
        this.governante = governante;
    }

    public int getPopulacao() {
        return populacao;
    }

    public void setPopulacao(int populacao) {
        this.populacao = populacao;
    }

    public String getTipoGoverno() {
        return tipoGoverno;
    }

    public void setTipoGoverno(String tipoGoverno) {
        this.tipoGoverno = tipoGoverno;
    }

    public boolean isEmGuerra() {
        return emGuerra;
    }

    public void setEmGuerra(boolean emGuerra) {
        this.emGuerra = emGuerra;
    }

    public ArrayList<Ser> getSeres() {
        return seres;
    }

    public void setSeres(ArrayList<Ser> seres) {
        this.seres = seres;
    }

    
    
}
