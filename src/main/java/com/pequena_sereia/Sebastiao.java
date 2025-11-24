package com.pequena_sereia;

public class Sebastiao extends Crustaceo{
    private static Sebastiao instancia;

    
    private Sebastiao() {
        super(Salinidade.SALGADA); 

        this.setNumeroDePatas(4); 
        this.setCarapaca(true);
        this.setTipoDeAntena("Reta");
    }

    public static Sebastiao getInstancia() {
        if (instancia == null) {
            instancia = new Sebastiao();
        }
        return instancia;
    }

    public void falar() {
        System.out.println("Sebastião: A Ariel precisa seguir as regras do Rei Tritão!");
    }

    @Override
    public String toString() {
        return "Sebastiao " + super.toString();
    }
}
