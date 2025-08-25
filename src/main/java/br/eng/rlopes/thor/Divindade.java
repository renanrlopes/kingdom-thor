package br.eng.rlopes.thor;

public abstract class Divindade extends Ser {
    private String nome; 
    private String fraqueza; 
    private String governa; 
    private Mortal incorpora;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getFraqueza() {
        return fraqueza;
    }
    public void setFraqueza(String fraqueza) {
        this.fraqueza = fraqueza;
    }
    public String getGoverna() {
        return governa;
    }
    public void setGoverna(String governa) {
        this.governa = governa;
    }
    public Mortal getIncorpora() {
        return incorpora;
    }
    public void setIncorpora(Mortal incorpora) {
        this.incorpora = incorpora;
    } 

}