package model;

public class Pivo extends Jogador{

    public Pivo(String nome) {
        super(nome);
    }

    @Override
    public double calcularNota(Partida partida) {
     int erros = partida.getArremessosTent() - partida.getArremessosConv();
     
    double base =(erros* 0.7 + partida.getTurnovers()*1.0)*-1.0;

     base += partida.getPontos()*1 + partida.getAssistencias()*0.8 + partida.getRebotes()*1.4 + 
     partida.getRoubosBola()*1 + partida.getTocos()*1.8;

     double notaBruta = 6.5 +((base-12.0)/10.0);
     return Math.max(3.0, Math.min(10.0, notaBruta));

    }


}