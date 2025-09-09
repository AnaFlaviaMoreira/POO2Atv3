package org.model;

public class Ingresso {
    private EnumIngresso tipoIngresso;
    private int qntIngressosMeia;
    private int qntIngressosInteira;
    private Filmes filmes;
    private double valor;

    public Ingresso() {
        this.tipoIngresso = EnumIngresso.INGRESSO_INTEIRA;
        this.qntIngressosMeia = 0;
        this.qntIngressosInteira = 0;
        this.filmes = new Filmes();
        this.valor = 0;
    }

    public Ingresso(EnumIngresso tipoIngresso, int qntIngressosMeia, int qntIngressosInteira, Filmes filmes, double valor) {
        this.tipoIngresso = tipoIngresso;
        this.qntIngressosMeia = qntIngressosMeia;
        this.qntIngressosInteira = qntIngressosInteira;
        this.filmes = filmes;
        this.valor = valor;
    }

    public EnumIngresso getTipoIngresso() {
        return tipoIngresso;
    }

    public void setTipoIngresso(EnumIngresso tipoIngresso) {
        this.tipoIngresso = tipoIngresso;
    }

    public int getQntIngressosMeia() {
        return qntIngressosMeia;
    }

    public void setQntIngressosMeia(int qntIngressosMeia) {
        this.qntIngressosMeia = qntIngressosMeia;
    }

    public int getQntIngressosInteira() {
        return qntIngressosInteira;
    }

    public void setQntIngressosInteira(int qntIngressosInteira) {
        this.qntIngressosInteira = qntIngressosInteira;
    }

    public Filmes getFilmes() {
        return filmes;
    }

    public void setFilmes(Filmes filmes) {
        this.filmes = filmes;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void Ingresso(){
        System.out.println("O tipo do inresso é: "+ tipoIngresso);
        System.out.println("A quantidade de ingressos do tipo meia é; "+ qntIngressosMeia);
        System.out.println("A quantidade de ingressos do tipo inteira é; "+ qntIngressosInteira);
        System.out.println("Esse ingresso se refere ao filme: ; "+ filmes);
        System.out.println("O valor do ingresso é: ; "+ valor);
    }

    @Override
    public String toString() {
        return "Ingresso{" +
                "tipoIngresso=" + tipoIngresso +
                ", qntIngressosMeia=" + qntIngressosMeia +
                ", qntIngressosInteira=" + qntIngressosInteira +
                ", filmes=" + filmes +
                ", valor=" + valor +
                '}';
    }
}
