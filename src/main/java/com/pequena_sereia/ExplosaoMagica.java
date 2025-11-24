package com.pequena_sereia;

public class ExplosaoMagica implements PoderImplementacao{

    @Override
    public void executarPoder() {
        System.out.println("Poder: explosão mágica \n Ocorreu uma explosão mágica");
    }

    @Override
    public boolean usoPoder(int custo) {
        custo = 25;
        return true;
    }

}
