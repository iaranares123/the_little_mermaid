package com.pequena_sereia;

public class Peixe extends Comuns{

    
    @Override
    public String toString() {
        return "\n Peixe \n numeroDeEscamas=" + numeroDeEscamas + "\n cor=" + cor + " \n formatoDoCorpo=" + formatoDoCorpo;
    }

    public Peixe(Salinidade tipo) {
        super(tipo);
    }

    @Override
    public void comer() {}

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    private int numeroDeEscamas;
    private String cor;
    private String formatoDoCorpo;
    
    public int getNumeroDeEscamas() {
        return numeroDeEscamas;
    }

    public void setNumeroDeEscamas(int numeroDeEscamas) {
        this.numeroDeEscamas = numeroDeEscamas;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getFormatoDoCorpo() {
        return formatoDoCorpo;
    }

    public void setFormatoDoCorpo(String formatoDoCorpo) {
        this.formatoDoCorpo = formatoDoCorpo;
    }
}
