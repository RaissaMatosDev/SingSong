package br.com.raissa.minhasmusicas;

public class Audio {
   private String titulo;
   private int totalRep;
   private int totalCurt;
   private int classificacao;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getTotalRep() {
        return totalRep;
    }

    public void setTotalRep(int totalRep) {
        this.totalRep = totalRep;
    }

    public int getTotalCurt() {
        return totalCurt;
    }

    public void setTotalCurt(int totalCurt) {
        this.totalCurt = totalCurt;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(int classificacao) {
        this.classificacao = classificacao;
    }

    public void curtir() {
        this.totalCurt++;
    }

    public void reproduzir() {
        this.totalRep++;
    }
}
