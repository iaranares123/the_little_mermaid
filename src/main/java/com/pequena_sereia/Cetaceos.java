package com.pequena_sereia;

public class Cetaceos extends Comuns
{

    public Cetaceos(Salinidade tipo) {
        super(tipo);
    }

    @Override
    public void comer() {}

    @Override
    public void locomover() {}

    @Override
    public void respirar() {}

    private String respiracao;
    private boolean usaEcolocalizacao;
    
    public String getRespiracao() {
        return respiracao;
    }

    public void setRespiracao(String respiracao) {
        this.respiracao = respiracao;
    }

    public boolean isUsaEcolocalizacao() {
        return usaEcolocalizacao;
    }

    public void setUsaEcolocalizacao(boolean usaEcolocalizacao) {
        this.usaEcolocalizacao = usaEcolocalizacao;
    }
}
