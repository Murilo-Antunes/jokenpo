package br.com.senai.jandira.ds1t.jokenpo.model;

import br.com.senai.jandira.ds1t.jokenpo.JokenpoApp;

import java.util.Random;
import java.util.Scanner;

public class Jokenpo {
    int jogadaPlayer;
    int jogadaMaquina;
    int isVencedorPlayer;
    String recomecoPartida;
    String vencedor;

    public  void escolherJogadaDoPlayer(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("escolha uma opção:");
        System.out.println("(1) pedra");
        System.out.println("(2) papel");
        System.out.println("(3) tesoura");
        System.out.println("----------------------------------------------------------------------------");

        System.out.print("Digite a sua escolha: ");
        jogadaPlayer = leitor.nextInt();

        escolherJogadaDaMaquina();

    }

    public void escolherJogadaDaMaquina(){
        Random aleatorio = new Random();

        jogadaMaquina = aleatorio.nextInt(3) + 1;

        definirVencedor();
    }

    public void definirVencedor(){
        if (jogadaPlayer == 1 && jogadaMaquina == 1){
            isVencedorPlayer = 1;
        } else if (jogadaPlayer == 1 && jogadaMaquina == 2) {
            isVencedorPlayer = 2;
        } else if (jogadaPlayer == 1 && jogadaMaquina == 3) {
            isVencedorPlayer = 3;
        } else if (jogadaPlayer == 2 && jogadaMaquina == 1) {
            isVencedorPlayer = 3;
        } else if (jogadaPlayer == 2 && jogadaMaquina == 2) {
            isVencedorPlayer = 1;
        } else if (jogadaPlayer == 2 && jogadaMaquina == 3) {
            isVencedorPlayer = 2;
        } else if (jogadaPlayer == 3 && jogadaMaquina == 1) {
            isVencedorPlayer = 2;
        } else if (jogadaPlayer == 3 && jogadaMaquina == 2) {
            isVencedorPlayer = 3;
        }else if (jogadaPlayer == 3 && jogadaMaquina == 3){
            isVencedorPlayer = 1;
        }

        mostrarVencedor();
    }

    public void mostrarVencedor(){
        String jogadaPlayerString;
        String jogadaMaquinaString;


        if (jogadaPlayer == 1){
            jogadaPlayerString = "Pedra";
        } else if (jogadaPlayer == 2) {
            jogadaPlayerString = "Papel";
        }else {
            jogadaPlayerString = "Tesoura";
        }

        if (jogadaMaquina == 1){
            jogadaMaquinaString = "Pedra";
        } else if (jogadaMaquina == 2) {
            jogadaMaquinaString = "Papel";
        }else {
            jogadaMaquinaString = "Tesoura";
        }
        System.out.println("Sua escolha: " + jogadaPlayerString);
        System.out.println("Escolha da máquina: " + jogadaMaquinaString);

        if (isVencedorPlayer == 1) {
            vencedor = "Empate";
        }else if (isVencedorPlayer == 3) {
            vencedor = "Venceu";
        } else if (isVencedorPlayer == 2){
            vencedor = "Perdeu";
        }else{
            reiniciarPartida();
        }

        System.out.println(vencedor);

        reiniciarPartida();
    }

    public void reiniciarPartida(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("Reinciar a partida? (s/n)");
        recomecoPartida = leitor.nextLine();

        if (recomecoPartida.equals("s") || recomecoPartida.equals("S")){
            escolherJogadaDoPlayer();
        }else if (recomecoPartida.equals("n") || recomecoPartida.equals("N")){
            System.out.println("Obrigado por jogar");
        }
    }
}
