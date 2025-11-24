package com.pequena_sereia;

public abstract class Comuns extends Aquatico{

    public Comuns(Salinidade tipo) {
        super(tipo);
    }

    private int expectativaDeVida;
    private String camuflagem;
    private String defesaNatural;
    
    public int getExpectativaDeVida() {
        return expectativaDeVida;
    }
    public void setExpectativaDeVida(int expectativaDeVida) {
        this.expectativaDeVida = expectativaDeVida;
    }
    public String getCamuflagem() {
        return camuflagem;
    }
    public void setCamuflagem(String camuflagem) {
        this.camuflagem = camuflagem;
    }
    public String getDefesaNatural() {
        return defesaNatural;
    }
    public void setDefesaNatural(String defesaNatural) {
        this.defesaNatural = defesaNatural;
    }
    
}
