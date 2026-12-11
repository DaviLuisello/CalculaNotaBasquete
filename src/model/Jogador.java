package model;

import java.util.List; 
import java.util.ArrayList; 

public abstract class Jogador implements Avaliavel {
    private String nome;
    private List<Partida> historicoPartidas;
    
    public Jogador(String nome){
        this.nome = nome;
        this.historicoPartidas = new ArrayList<>();
    }

    public void registrarPartida(Partida partida){
        double nota = calcularNota(partida);
        partida.setNotaPartida(nota);
        historicoPartidas.add(partida);

    }

    private double calcularNota(Partida partida) {

    
    }

    public double calcularMediaPontos(){
        if(historicoPartidas.isEmpty()){
            return 0.0;
        } 
        double soma = 0.0;
        for-each(Partida p : historicoPartidas ){
            soma += get
        }

    }

     public double calcularMediaRebotes(){

    }

     public double calcularMediaAssistencias(){

    }

     public double calcularMediaRoubosBola(){

    }

     public double calcularMediaTocos(){

    }

     public double calcularMediaTurnovers(){

    }

     public double calcularMediaAproveitamento(){

    }

     public double calcularMediaNota(){

    }

    public List<Partida> getHistoricoPartidas(){
        return this.historicoPartidas;
    }

    public String getNome(){
        return this.nome;
    }


}
