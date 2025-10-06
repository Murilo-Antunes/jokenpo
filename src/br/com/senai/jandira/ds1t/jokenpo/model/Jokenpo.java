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

    //CORES
    String resetarCor = "\u001B[0m";
    String vermelho = "\u001B[31m";
    String verde = "\u001B[32m";
    String amarelo = "\u001B[33m";
    String negrito = "\u001B[1m";

    public void escolherJogadaDoPlayer(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("escolha uma opção:");
        System.out.println("(1) pedra");
        System.out.println("(2) papel");
        System.out.println("(3) tesoura");

        System.out.println();
        System.out.print("Digite a sua escolha: ");
        jogadaPlayer = leitor.nextInt();


        if (jogadaPlayer > 3 || jogadaPlayer < 1){
            System.out.println("----------------------------------------------------------------------------");
            System.out.println();
            System.out.println("Faça uma escolha válida, por favor!");
            System.out.println("----------------------------------------------------------------------------");
            System.out.println();
            escolherJogadaDoPlayer();
        }

        if (jogadaPlayer == 1){
            jogadaPlayerString = verde + "Pedra" + resetarCor;
        } else if (jogadaPlayer == 2) {
            jogadaPlayerString = verde + "Papel" + resetarCor;
        }else {
            jogadaPlayerString = verde + "Tesoura" + resetarCor;
        }

        escolherJogadaDaMaquina();
    }

    public void escolherJogadaDaMaquina(){
        Random aleatorio = new Random();

        jogadaMaquina = aleatorio.nextInt(3) + 1;

        if (jogadaMaquina == 1){
            jogadaMaquinaString = vermelho + "Pedra" + resetarCor;
        } else if (jogadaMaquina == 2) {
            jogadaMaquinaString = vermelho + "Papel" + resetarCor;
        }else {
            jogadaMaquinaString =  vermelho + "Tesoura" + resetarCor;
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
            resultadoFinal = amarelo + "VOCÊS EMPATARAM -_-" + resetarCor;
        }else if (isVencedorPlayer) {
            resultadoFinal = verde + "PARABÊNS PELA VITÓRIA! :)" + resetarCor;
        } else{
            resultadoFinal = vermelho + "VOCÊ PERDEU! :(" + resetarCor;
        }

        System.out.println("                        >>> " + resultadoFinal + " <<<");

        reiniciarPartida();
    }

    public void reiniciarPartida(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("----------------------------------------------------------------------------");

        System.out.println();

        System.out.println(negrito + "Gostaria de jogar novamente? (s/n)");
        recomecoPartida = leitor.nextLine();

        System.out.println("----------------------------------------------------------------------------");
        System.out.println();

        if (recomecoPartida.equals("s") || recomecoPartida.equals("S")){
            escolherJogadaDoPlayer();
        }else if (recomecoPartida.equals("n") || recomecoPartida.equals("N")){
            System.out.println("Muito obrigado por jogar! Volte sempre :)");
        }else {
            System.out.println("Faça uma escolha válida, por favor!");

            reiniciarPartida();
        }
    }
}
