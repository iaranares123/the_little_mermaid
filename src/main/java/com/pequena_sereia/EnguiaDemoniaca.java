package com.pequena_sereia;

public class EnguiaDemoniaca extends ItemMagico{

    public EnguiaDemoniaca(Salinidade tipo, Poder poder) {
        super(tipo, poder);
    }

    @Override
    public void comer() {}

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    private double voltagem;
    private boolean emiteLuz;
    
    
    public double getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(double voltagem) {
        this.voltagem = voltagem;
    }

    public boolean isEmiteLuz() {
        return emiteLuz;
    }

    public void setEmiteLuz(boolean emiteLuz) {
        this.emiteLuz = emiteLuz;
    }
}
