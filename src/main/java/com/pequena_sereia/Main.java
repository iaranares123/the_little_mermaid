package com.pequena_sereia;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("----------------------------");
        
        Reino r1 = new Marinho();
        r1.setGovernante("Tritão");
        r1.setNome("Atlantica");
        r1.setTipoGoverno("Monarquia");
        r1.setEmGuerra(true);
        System.out.println(r1);
       
        System.out.println("----------------------------");

        Sereia s = new Sereia(Salinidade.SALGADA, new Ofensivo(new CantoHipnotizante()));
        s.setNome("Ariel");
        s.setCorDoCabelo("vermelho");
        s.setNivelDeMagia(25);
        s.setSistemas(new ContratoMagico());
               
        Objeto o1= new ItemHumano();
        o1.setNome("Colar");
        o1.setMaterial("ouro");
        o1.setOrigem("terrestre");
        s.setObjetos(o1);
        s.setReino(r1);
        System.out.println(s + "\n Reino:"+r1.getNome());
        s.getPoder().usar();  
        
        System.out.println("----------------------------");
        
        Tritao t= new Tritao(Salinidade.SALGADA, new Suporte(new ExplosaoMagica()));
        t.setNome("Rei Tritão");
        t.setMana(10000);
        t.setArma("Tridente");
        t.setMarcaReal("Coroa");
        System.out.println(t);
        t.getPoder().usar();
    
        Reino r2 = new Terrestre();
        r2.setGovernante("Eric");
        r2.setNome("Reino de Eric");
        r2.setTipoGoverno("Monarquia");
        r2.setEmGuerra(false);

        System.out.println("----------------------------");
        
        Humano e = new Humano();
        e.setNome("Eric");
        e.setProfissao("principe");
        e.setLingua("inglês");
        e.setSistemas(new Navegacao());
       
        Objeto o2 = new ItemHumano();
        o2.setNome("Coroa");
        o2.setMaterial("ouro");
        o2.setOrigem("terrestre");
        e.setObjetos(o2);
        e.setReino(r2);
        System.out.println(e+" \n reino: \n "+r2.getNome());
        
        System.out.println("----------------------------");

        Sebastiao s1= Sebastiao.getInstancia();
        System.out.println(s1);

        System.out.println("----------------------------");

        Linguado l1= Linguado.getInstancia();
        System.out.println(l1);

        System.out.println("----------------------------");

        Polvo u = new Polvo(Salinidade.SALGADA, new Ofensivo(new ExplosaoMagica()));
        u.setSistemas(new ContratoMagico());
        u.setNome("Ursula");
        u.setCamuflagem("transformação");
        u.setPodeSair(false);
        u.setNivelDeMagia(10000);
        u.setReino(r1);

        Magico o4 = new Magico();
        o4.setDescricao("Cajado");
        o4.setMaterial("ferro");
        o4.setNivelPoder("alto");
        o4.setRestricaoUso("pessoas boas");
        o4.setNome("cajado da Ursula");
        o4.setOrigem("Pofundezas");
        o4.setTipoMagia("Má");
        u.setObjetos(o4);
        System.out.println(u + "\n Reino:"+r1.getNome()); 
        u.getPoder().usar();

    }
}
