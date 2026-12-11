package model;

public class Ala extends Jogador{

    public Ala(String nome) {
        super(nome);
    }

    @Override
    public double calcularNota(Partida partida) {
    int erros = partida.getArremessosTent() - partida.getArremessosConv();
    
    double base =(erros* 0.7 + partida.getTurnovers()*1.0)*-1.0;

     base += partida.getPontos()*1.1 + partida.getAssistencias()*1.1 + partida.getRebotes()*1.1 + 
     partida.getRoubosBola()*1.5 + partida.getTocos()*1.3;

     double notaBruta = 6.5 +((base-12.0)/10.0);
     return Math.max(3.0, Math.min(10.0, notaBruta));

    }


}