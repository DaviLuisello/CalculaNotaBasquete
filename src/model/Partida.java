package model;

public class Partida {
    
    private String adversario;
    private int pontos,rebotes,assistencias,roubosBola,tocos,
    turnovers,arremessosConv,arremessosTent;
    private double notaPartida;

    public Partida(String adversario, int pontos, int rebotes, 
        int assitencias, int roubosBola, int tocos,int turnovers, 
        int arremessosConv, int arremessosTent){
        
            this.adversario = adversario;
            this.pontos = pontos;
            this.assistencias = assitencias;
            this.rebotes = rebotes;
            this.roubosBola = roubosBola;
            this.tocos = tocos;
            this.turnovers = turnovers;
            this.arremessosConv = arremessosConv;
            this.arremessosTent = arremessosTent;
            this.notaPartida = 0.0;

    }
    public double getAproveitamentoArremessos(){
        if(arremessosTent == 0){
            return 0;
        } else{
            return ((double)arremessosConv/arremessosTent)*100;
        }
    }

    public int getPontos(){
        return this.pontos;
    }
    public int getRebotes(){
        return this.rebotes;
    }
    public int getAssistencias(){
        return this.assistencias;
    }
    public int getRoubosBola(){
        return this.roubosBola;
    }
    public int getTocos(){
        return this.tocos;
    }
    public int getTurnovers(){
        return this.turnovers;
    }
    public int getArremessosConv(){
        return this.arremessosConv;
    }
    public int getArremessosTent(){
        return this.arremessosTent;
    }
    public String getAdversario(){
        return this.adversario;
    }

    public double getNotaPartida(){
        return this.notaPartida;
    }

    public void setNotaPartida(double notaPartida){
        this.notaPartida = notaPartida;
    }

}
