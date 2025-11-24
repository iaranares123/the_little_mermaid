package com.pequena_sereia;

public class Linguado extends Peixe{

    private static Linguado instancia;

    
    private Linguado() {
        super(Salinidade.SALGADA);
        this.setNumeroDeEscamas(50);
        this.setCor("Amarelo");
        this.setFormatoDoCorpo("Oval");
    }

    public static Linguado getInstancia() {
        if (instancia == null) {
            instancia = new Linguado();
        }
        return instancia;
    }

    public void falar() {
        System.out.println("Linguado: Eu sou o melhor amigo da Ariel!");
    }

    @Override
    public String toString() {
        return "Linguado \n"+ super.toString();
    }
}

