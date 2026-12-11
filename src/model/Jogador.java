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

    public double calcularMediaPontos(){
        if(historicoPartidas.isEmpty()){
            return 0.0;
        } 
        double soma = 0.0;
        for(Partida p : historicoPartidas ){
            soma += p.getPontos();
        }
        return soma/historicoPartidas.size();

    }

     public double calcularMediaRebotes(){

          if(historicoPartidas.isEmpty()){
            return 0.0;
        } 
        double soma = 0.0;
        for(Partida p : historicoPartidas ){
            soma += p.getRebotes();
        }
        return soma/historicoPartidas.size();
    }

     public double calcularMediaAssistencias(){

          if(historicoPartidas.isEmpty()){
            return 0.0;
        } 
        double soma = 0.0;
        for(Partida p : historicoPartidas ){
            soma += p.getAssistencias();
        }
        return soma/historicoPartidas.size();
    }

     public double calcularMediaRoubosBola(){

          if(historicoPartidas.isEmpty()){
            return 0.0;
        } 
        double soma = 0.0;
        for(Partida p : historicoPartidas ){
            soma += p.getRoubosBola();
        }
        return soma/historicoPartidas.size();
    }

     public double calcularMediaTocos(){
          if(historicoPartidas.isEmpty()){
            return 0.0;
        } 
        double soma = 0.0;
        for(Partida p : historicoPartidas ){
            soma += p.getTocos();
        }
        return soma/historicoPartidas.size();

    }

     public double calcularMediaTurnovers(){
          if(historicoPartidas.isEmpty()){
            return 0.0;
        } 
        double soma = 0.0;
        for(Partida p : historicoPartidas ){
            soma += p.getTurnovers();
        }
        return soma/historicoPartidas.size();

    }

     public double calcularMediaAproveitamento(){

          if(historicoPartidas.isEmpty()){
            return 0.0;
        } 
        double soma = 0.0;
        for(Partida p : historicoPartidas ){
            soma += p.getAproveitamentoArremessos();
        }
        return soma/historicoPartidas.size();

    }

     public double calcularMediaNota(){

          if(historicoPartidas.isEmpty()){
            return 0.0;
        } 
        double soma = 0.0;
        for(Partida p : historicoPartidas ){
            soma += p.getNotaPartida();
        }
        return soma/historicoPartidas.size();
    }

    public List<Partida> getHistoricoPartidas(){
        return this.historicoPartidas;
    }

    public String getNome(){
        return this.nome;
    }


}
