package com.pequena_sereia;

public class Magico extends Objeto{
    private String tipoMagia;
    private String nivelPoder;
    private String restricaoUso;
    
    @Override
    public String toString() {
        return "\n Objeto Magico : \n tipoMagia=" + tipoMagia + "\n nivelPoder=" + nivelPoder + "\n restricaoUso=" + restricaoUso  +super.toString();
    }
    public String getTipoMagia() {
        return tipoMagia;
    }
    public void setTipoMagia(String tipoMagia) {
        this.tipoMagia = tipoMagia;
    }
    public String getNivelPoder() {
        return nivelPoder;
    }
    public void setNivelPoder(String nivelPoder) {
        this.nivelPoder = nivelPoder;
    }
    public String getRestricaoUso() {
        return restricaoUso;
    }
    public void setRestricaoUso(String restricaoUso) {
        this.restricaoUso = restricaoUso;
    }
}
