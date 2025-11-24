package com.pequena_sereia;

public class CantoHipnotizante implements PoderImplementacao{

    @Override
    public void executarPoder() {
        System.out.println("Poder: canto hipnotizante \n Ocorreu um canto hipnotizante");
    }

    @Override
    public boolean usoPoder(int custo) {
        custo = 10;
        return true;
    }

}
