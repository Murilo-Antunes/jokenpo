package br.com.senai.jandira.ds1t.jokenpo;

import br.com.senai.jandira.ds1t.jokenpo.model.Jokenpo;


public class JokenpoApp {
    public static void main(String[] args) {
        System.out.println("----------------------------------------------------------------------------");
        System.out.println("*** VAMOS JOGAR JOKENPO  *** ");
        System.out.println("----------------------------------------------------------------------------");

        Jokenpo jokenpo = new Jokenpo();

        jokenpo.escolherJogadaDoPlayer();
    }
}
