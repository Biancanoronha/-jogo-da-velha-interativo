package src.main.java;
import java.util.Random;
import java.util.Scanner;

class JogoDaVelha
{
    private Jogador jogador1;
    private Jogador jogador2;
    private Tabuleiro tabuleiro;

    public JogoDaVelha(Jogador jogador1, Jogador jogador2, Tabuleiro tabuleiro) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.tabuleiro = tabuleiro;
    }

    private void iniciar() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int linha, coluna;
        int partida = 1;

        while (!tabuleiro.acabouOJogo())
        {
            System.out.println("Partida " + partida);

            // Vez do jogador humano (Jogador 1)
            System.out.println("Jogador 1 (voce - " + jogador1.getSimbolo() + "):");
            do {
                System.out.print("Linha (0, 1 ou 2): ");
                linha = Integer.parseInt(scanner.nextLine());
                System.out.print("Coluna (0, 1 ou 2): ");
                coluna = Integer.parseInt(scanner.nextLine());
                if (!tabuleiro.jogar(jogador1.getSimbolo(), linha, coluna)) {
                    System.out.println("Casa ocupada, tente novamente.");
                } else {
                    break;
                }
            } while (true);

            if (tabuleiro.acabouOJogo()) {
                break;
            }

            // Vez da maquina (Jogador 2)
            System.out.println("Jogador 2 (maquina - " + jogador2.getSimbolo() + "):");
            do {
                linha = random.nextInt(0, 3);
                coluna = random.nextInt(0, 3);
            } while (!tabuleiro.jogar(jogador2.getSimbolo(), linha, coluna));

            partida++;
        }

        // Resultado final
        char vencedor = tabuleiro.getVencedor();
        if (vencedor == jogador1.getSimbolo()) {
            System.out.println("O jogador 1 ganhou");
        } else if (vencedor == jogador2.getSimbolo()) {
            System.out.println("O jogador 2 ganhou");
        } else {
            System.out.println("O jogo terminou empatado.");
        }

        System.out.println("Criado por Bianca Teixeira");
        scanner.close();
    }

    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in);

        // Perguntar ao jogador humano qual simbolo ele quer usar
        char simboloHumano, simboloMaquina;
        System.out.print("Escolha seu simbolo (X ou O): ");
        String entrada = scanner.nextLine().toUpperCase();
        simboloHumano = entrada.charAt(0);

        if (simboloHumano == 'X') {
            simboloMaquina = 'O';
        } else {
            simboloMaquina = 'X';
        }

        System.out.println("Voce jogara com: " + simboloHumano);
        System.out.println("A maquina jogara com: " + simboloMaquina);

        Jogador jogador1 = new Jogador(simboloHumano);
        Jogador jogador2 = new Jogador(simboloMaquina);
        Tabuleiro tabuleiro = new Tabuleiro();

        JogoDaVelha jogoDaVelha;
        jogoDaVelha = new JogoDaVelha(jogador1, jogador2, tabuleiro);
        jogoDaVelha.iniciar();
    }
}
