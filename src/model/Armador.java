package model;

public class Armador extends Jogador{

    public Armador(String nome) {
        super(nome);
    }

    @Override
    public double calcularNota(Partida partida) {
    int erros = partida.getArremessosTent() - partida.getArremessosConv();
     double base =(erros* 0.7 +partida.getTurnovers()*1.0)*-1.0;

     base += partida.getPontos()*1 + partida.getAssistencias()*1.5 + partida.getRebotes()*0.8 + 
     partida.getRoubosBola()*1.8 + partida.getTocos()*0.8;

     double notaBruta = 6.5 +((base-12.0)/10.0);
     return Math.max(3.0, Math.min(10.0, notaBruta));

    }


}
