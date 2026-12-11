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
            exibirMenu(jogador);
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1 -> {
        
                        System.out.print("Digite o nome do Adversario: ");
                        String adversario = scanner.nextLine();
                        System.out.print("Digite a quantidade de Pontos: ");
                        int pontos = scanner.nextInt();
                        System.out.print("Digite a quantidade de Rebotes: ");
                        int rebotes = scanner.nextInt();
                        System.out.print("Digite a quantidade de Assistencias: ");
                        int assistencias = scanner.nextInt();
                        System.out.print("Digite a quantidade de Roubos de Bola: ");
                        int roubosBola = scanner.nextInt();
                        System.out.print("Digite a quantidade de Tocos: ");
                        int tocos = scanner.nextInt();
                        System.out.print("Digite a quantidade de Turnovers: ");
                        int turnovers = scanner.nextInt();
                        System.out.print("Digite a quantidade de Arremessos tentados: ");
                        int arremessosTent = scanner.nextInt();
                        System.out.print("Digite a quantidade de Arremessos Convertidos: ");
                        int arremessosConv = scanner.nextInt();
                        scanner.nextLine();

                         if(arremessosConv > arremessosTent){
                            System.out.println("Erro: arremessos convertidos não podem superar os tentados.");
                            break;
                        }

                        Partida partida = new Partida(adversario, pontos, rebotes, assistencias, 
                        roubosBola, tocos, turnovers, arremessosConv, arremessosTent);
                        
                        jogador.registrarPartida(partida);
    
                        System.out.printf("Nota da partida: %.2f %s%n",
                        partida.getNotaPartida(),obterSelo(partida.getNotaPartida()));

                    }

                    case 2 -> {
                        if(jogador.getHistoricoPartidas().isEmpty()){
                            System.out.println("O historico de partidas esta vazio");
                            break;
                        }

                       System.out.println("\nADVERSÁRIO      | PTS | REB | AST | ROB | TOC | TOV |  FG%  | NOTA");
                       System.out.println("---------------------------------------------------------------------");
                       for (Partida p : jogador.getHistoricoPartidas()) {
                        System.out.printf("%-15s | %3d | %3d | %3d | %3d | %3d | %3d | %4.1f%% | %.2f%n",
                        p.getAdversario(), p.getPontos(), p.getRebotes(), p.getAssistencias(),
                        p.getRoubosBola(), p.getTocos(), p.getTurnovers(),
                        p.getAproveitamentoArremessos(), p.getNotaPartida());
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
                     System.out.printf("Media de Notas: %.2f %s%n",jogador.calcularMediaNota(),
                     obterSelo(jogador.calcularMediaNota()));
                     System.out.println("-----------------------------");
            
                    }

                    case 4 -> {
                        if(jogador.getHistoricoPartidas().isEmpty()){
                            System.out.println("O historico de partidas esta vazio");
                            break;
                        }
                        for(Partida p: jogador.getHistoricoPartidas()){
                        System.out.printf("Adversario da partida: %s%n", p.getAdversario());
                        System.out.printf("Nota na partida: %.2f %s%n",p.getNotaPartida(),
                        obterSelo(p.getNotaPartida()));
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

   
    private static void exibirMenu(Jogador jogador) {
    System.out.println("\n=========================================");
    System.out.printf("   %s (%s) - SIMULADOR NBA%n",
            jogador.getNome().toUpperCase(),
            jogador.getClass().getSimpleName());
    System.out.println("=========================================");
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

    private static String obterSelo(double nota){
        if(nota >= 9.0){
            String selo = "[ATUAÇÃO DE GALA]";
            return selo;
        } else if(nota >= 7.5){
            String selo = "[DESTAQUE]";
            return selo;
        } else if(nota >= 6.5){
            String selo = "[NA MÉDIA]";
            return selo;
        } else{
            String selo ="[ABAIXO DO ESPERADO]";
            return selo;
        }
    }
}