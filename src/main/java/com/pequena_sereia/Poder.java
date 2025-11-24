package com.pequena_sereia;

public abstract class Poder {
    private PoderImplementacao poder;

    public Poder(PoderImplementacao poder) {
        this.poder=poder;
    }

    public void usar()
    {
        this.poder.executarPoder();
    }

    public PoderImplementacao getPoder() {
        return poder;
    }

    public void setPoder(PoderImplementacao poder) {
        this.poder = poder;
    }
}
