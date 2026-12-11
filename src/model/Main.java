package model;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;
        int escolha = -1;

        System.out.println("Insira o Nome do Jogador:");
        String nome = scanner.nextLine();

        Jogador jogador = null;

        while (escolha != 0 && jogador == null ){
            exibirMenuPosicao();
            try {
                escolha = scanner.nextInt();
                scanner.nextLine();

                switch (escolha) {
                    case 1 -> jogador = new Armador(nome);
                    case 2 -> jogador = new Ala(nome);
                    case 3 -> jogador = new Pivo(nome);
                    case 0 -> System.out.println("Encerrando a Calculadora de Nota de Basquete !!!");
                    default -> System.out.println("Opção inválida! Escolha um número entre 0 e 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                scanner.nextLine();
            }
        }

        while (opcao != 0 && jogador != null) {
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1 -> {
        
                        System.out.println("Digite o nome do Adversario: \n");
                        String adversario = scanner.nextLine();
                        System.out.println("Digite a quantidade de Pontos: \n");
                        int pontos = scanner.nextInt();
                        System.out.println("Digite a quantidade de Rebotes: \n");
                        int rebotes = scanner.nextInt();
                        System.out.println("Digite a quantidade de Assistencias: \n");
                        int assistencias = scanner.nextInt();
                        System.out.println("Digite a quantidade de Roubos de Bola: \n");
                        int roubosBola = scanner.nextInt();
                        System.out.println("Digite a quantidade de Tocos: \n");
                        int tocos = scanner.nextInt();
                        System.out.println("Digite a quantidade de Turnovers: \n");
                        int turnovers = scanner.nextInt();
                        System.out.println("Digite a quantidade de Arremessos tentados: \n");
                        int arremessosTent = scanner.nextInt();
                        System.out.println("Digite a quantidade de Arremessos Convertidos: \n");
                        int arremessosConv = scanner.nextInt();
                        scanner.nextLine();

                         if(arremessosConv > arremessosTent){
                            System.out.println("Erro: arremessos convertidos não podem superar os tentados.");
                            break;
                        }

                        Partida partida = new Partida(adversario, pontos, rebotes, assistencias, 
                        roubosBola, tocos, turnovers, arremessosConv, arremessosTent);
                        
                        jogador.registrarPartida(partida);
                        System.out.printf("Nota da partida: %.2f%n", partida.getNotaPartida());

                    }

                    case 2 -> {
                        if(jogador.getHistoricoPartidas().isEmpty()){
                            System.out.println("O historico de partidas esta vazio");
                            break;
                        }

                        for(Partida p: jogador.getHistoricoPartidas()){
                            System.out.printf("Adversario da partida: %s%n", p.getAdversario());
                            System.out.printf("Pontos na partida: %d%n", p.getPontos());
                            System.out.printf("Rebotes na partida: %d%n", p.getRebotes());
                            System.out.printf("Assistencias na partida: %d%n", p.getAssistencias());
                            System.out.printf("Roubos de Bola na partida: %d%n", p.getRoubosBola());
                            System.out.printf("Tocos na partida: %d%n", p.getTocos());
                            System.out.printf("Turnovers na partida: %d%n", p.getTurnovers());
                            System.out.printf("Aproveitamento de Arremessos na partida: %.2f%n", p.getAproveitamentoArremessos());
                            System.out.printf("Nota na partida: %.2f%n", p.getNotaPartida());
                            System.out.println("-----------------------------");

                        }

                    }

                    case 3 -> {
                        if(jogador.getHistoricoPartidas().isEmpty()){
                            System.out.println("O historico de partidas esta vazio");
                            break;
                        }

                    System.out.printf("Jogador: %s | Posição: %s%n", jogador.getNome(), jogador.getClass().getSimpleName());
                     System.out.printf("Media de Pontos: %.2f%n", jogador.calcularMediaPontos());
                     System.out.printf("Media de Rebotes: %.2f%n", jogador.calcularMediaRebotes());
                     System.out.printf("Media de Assitencias: %.2f%n", jogador.calcularMediaAssistencias());
                     System.out.printf("Media de Roubos de Bola: %.2f%n", jogador.calcularMediaRoubosBola());
                     System.out.printf("Media de Tocos: %.2f%n", jogador.calcularMediaTocos());
                     System.out.printf("Media de Turnovers: %.2f%n", jogador.calcularMediaTurnovers());
                     System.out.printf("Media de Aproveitamento: %.2f%n", jogador.calcularMediaAproveitamento());
                     System.out.printf("Media de Notas: %.2f%n", jogador.calcularMediaNota());
                     System.out.println("-----------------------------");
            
                    }

                    case 4 -> {
                        if(jogador.getHistoricoPartidas().isEmpty()){
                            System.out.println("O historico de partidas esta vazio");
                            break;
                        }
                        for(Partida p: jogador.getHistoricoPartidas()){
                        System.out.printf("Adversario da partida: %s%n", p.getAdversario());
                        System.out.printf("Nota na partida: %.2f%n", p.getNotaPartida());
                        System.out.println("-----------------------------");
                    }
                }

                     case 0 -> System.out.println("Encerrando a Calculadora de Nota de Basquete !!!");
                    default -> System.out.println("Opção inválida! Escolha um número entre 0 e 4.");

                }
                }
             catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== CALCULADORA DE NOTA DE BASQUETE ===");
        System.out.println("1. Registrar nova Partida");
        System.out.println("2. Ver Historico de Partidas");
        System.out.println("3. Ver medias da temporada");
        System.out.println("4. Ver Notas da temporada");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }
     private static void exibirMenuPosicao() {
        System.out.println("Insira a Posição do Jogador:");
        System.out.println("1. Armador");
        System.out.println("2. Ala");
        System.out.println("3. Pivo");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }
}