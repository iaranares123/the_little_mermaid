package com.pequena_sereia;

public class Marinho extends Reino{
    private String tipoDeDefesa;
    private boolean corais;
    
    
    @Override
    public String toString() {
        return "\n Reino marinho \n" + super.toString();
    }
    public String getTipoDeDefesa() {
        return tipoDeDefesa;
    }
    public void setTipoDeDefesa(String tipoDeDefesa) {
        this.tipoDeDefesa = tipoDeDefesa;
    }
    public boolean isCorais() {
        return corais;
    }
    public void setCorais(boolean corais) {
        this.corais = corais;
    }
}
