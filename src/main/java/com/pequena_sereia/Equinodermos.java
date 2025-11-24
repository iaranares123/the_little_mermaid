package com.pequena_sereia;

public class Equinodermos extends Comuns{
    public Equinodermos(Salinidade tipo) {
        super(tipo);
    }

    @Override
    public void comer() {
        System.out.println("comem moluscos");
    }

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    private String tipoSimetria;
    private boolean regenera;
    
    public String getTipoSimetria() {
        return tipoSimetria;
    }

    public void setTipoSimetria(String tipoSimetria) {
        this.tipoSimetria = tipoSimetria;
    }

    public boolean isRegenera() {
        return regenera;
    }

    public void setRegenera(boolean regenera) {
        this.regenera = regenera;
    }
}
