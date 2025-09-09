package org.model;

public class Salas {
    private int numSala;
    private int quantidadePoltronas;

    public Salas() {
        this.numSala = 0;
        this.quantidadePoltronas = 0;
    }

    public Salas(int numSala, int quantidadePoltronas) {
        this.numSala = numSala;
        this.quantidadePoltronas = quantidadePoltronas;
    }

    public int getNumSala() {
        return numSala;
    }

    public void setNumSala(int numSala) {
        this.numSala = numSala;
    }

    public int getQuantidadePoltronas() {
        return quantidadePoltronas;
    }

    public void setQuantidadePoltronas(int quantidadePoltronas) {
        this.quantidadePoltronas = quantidadePoltronas;
    }

    public void Salas(){
        System.out.println("O número da sala é: "+ numSala);
        System.out.println("A quantidade de pultronas na sala é: "+ quantidadePoltronas);
    }

    @Override
    public String toString() {
        return "Salas{" +
                "numSala=" + numSala +
                ", quantidadePoltronas=" + quantidadePoltronas +
                '}';
    }
}
