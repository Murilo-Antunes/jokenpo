package br.com.senai.jandira.ds1t.jokenpo.model;

import java.util.Random;
import java.util.Scanner;

public class Jokenpo {
    int jogadaPlayer;
    int jogadaMaquina;
    boolean isVencedorPlayer;
    boolean isEmpate;
    String recomecoPartida;
    String resultadoFinal;
    String jogadaPlayerString;
    String jogadaMaquinaString;

    public  void escolherJogadaDoPlayer(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("escolha uma opção:");
        System.out.println("(1) pedra");
        System.out.println("(2) papel");
        System.out.println("(3) tesoura");

        System.out.println();
        System.out.print("Digite a sua escolha: ");
        jogadaPlayer = leitor.nextInt();


        if (jogadaPlayer > 3 || jogadaPlayer < 1){
            System.out.println();
            System.out.println("Faça uma escolha válida, por favor!");
            System.out.println();
            escolherJogadaDoPlayer();
        }

        if (jogadaPlayer == 1){
            jogadaPlayerString = "Pedra";
        } else if (jogadaPlayer == 2) {
            jogadaPlayerString = "Papel";
        }else {
            jogadaPlayerString = "Tesoura";
        }

        escolherJogadaDaMaquina();
    }

    public void escolherJogadaDaMaquina(){
        Random aleatorio = new Random();

        jogadaMaquina = aleatorio.nextInt(3) + 1;

        if (jogadaMaquina == 1){
            jogadaMaquinaString = "Pedra";
        } else if (jogadaMaquina == 2) {
            jogadaMaquinaString = "Papel";
        }else {
            jogadaMaquinaString = "Tesoura";
        }

        definirVencedor();
    }

    public void definirVencedor(){
        if (jogadaPlayer == 1 && jogadaMaquina == 1){
            isVencedorPlayer = false;
            isEmpate = true;
        } else if (jogadaPlayer == 1 && jogadaMaquina == 2) {
            isVencedorPlayer = false;
            isEmpate = false;
        } else if (jogadaPlayer == 1 && jogadaMaquina == 3) {
            isVencedorPlayer = true;
            isEmpate = false;
        } else if (jogadaPlayer == 2 && jogadaMaquina == 1) {
            isVencedorPlayer = true;
            isEmpate = false;
        } else if (jogadaPlayer == 2 && jogadaMaquina == 2) {
            isVencedorPlayer = false;
            isEmpate = true;
        } else if (jogadaPlayer == 2 && jogadaMaquina == 3) {
            isVencedorPlayer = false;
            isEmpate = false;
        } else if (jogadaPlayer == 3 && jogadaMaquina == 1) {
            isVencedorPlayer = false;
            isEmpate = false;
        } else if (jogadaPlayer == 3 && jogadaMaquina == 2) {
            isVencedorPlayer = true;
            isEmpate = false;
        }else if (jogadaPlayer == 3 && jogadaMaquina == 3){
            isVencedorPlayer = false;
            isEmpate = true;
        }

        mostrarVencedor();
    }

    public void mostrarVencedor(){

        System.out.println("----------------------------------------------------------------------------");
        System.out.println();
        System.out.println("A sua escolha foi: " + jogadaPlayerString);
        System.out.println("A escolha da máquina foi: " + jogadaMaquinaString);

        System.out.println();

        if (isEmpate) {
            resultadoFinal = "VOCÊS EMPATARAM -_-";
        }else if (isVencedorPlayer) {
            resultadoFinal = "PARABÊNS PELA VITÓRIA! :)";
        } else if (!isVencedorPlayer){
            resultadoFinal = "VOCÊ PERDEU! :(";
        }else{
            reiniciarPartida();
        }

        System.out.println("                        >>> " + resultadoFinal + " <<<");

        reiniciarPartida();
    }

    public void reiniciarPartida(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("----------------------------------------------------------------------------");

        System.out.println();

        System.out.println("Gostaria de jogar novamente? (s/n)");
        recomecoPartida = leitor.nextLine();

        System.out.println("----------------------------------------------------------------------------");
        System.out.println();

        if (recomecoPartida.equals("s") || recomecoPartida.equals("S")){
            escolherJogadaDoPlayer();
        }else if (recomecoPartida.equals("n") || recomecoPartida.equals("N")){
            System.out.println("Muito obrigado por jogar! Volte sempre :)");
        }else {
            System.out.println();
            System.out.println("Faça uma escolha válida, por favor!");
            System.out.println();

            reiniciarPartida();
        }
    }
}
