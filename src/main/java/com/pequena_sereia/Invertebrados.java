package com.pequena_sereia;

public class Invertebrados extends Comuns{
    public Invertebrados(Salinidade tipo) {
        super(tipo);
    }

    @Override
    public void comer() {}

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    private String tipoCorpo;
    private boolean temConcha;
   
    public String getTipoCorpo() {
        return tipoCorpo;
    }

    public void setTipoCorpo(String tipoCorpo) {
        this.tipoCorpo = tipoCorpo;
    }

    public boolean isTemConcha() {
        return temConcha;
    }

    public void setTemConcha(boolean temConcha) {
        this.temConcha = temConcha;
    }
}
