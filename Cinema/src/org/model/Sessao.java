package org.model;

import java.time.LocalTime;

public class Sessao {
    Filmes filme;
    Salas sala;
    LocalTime horario;

    public Sessao() {
        this.filme = new Filmes();
        this.sala = new Salas();
        this.horario = LocalTime.of(00,00);
    }

    public Sessao(Filmes filme, Salas sala, LocalTime horario) {
        this.filme = filme;
        this.sala = sala;
        this.horario = horario;
    }

    public Filmes getFilme() {
        return filme;
    }

    public void setFilme(Filmes filme) {
        this.filme = filme;
    }

    public Salas getSala() {
        return sala;
    }

    public void setSala(Salas sala) {
        this.sala = sala;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public void Sessao() {
        System.out.println("O filme apresentado na sessão é: " + filme);
        System.out.println("A sessão ocorrerá na Sala: "+ sala);
        System.out.println("A sessão ocorrerá no horário: "+ horario);
    }

    @Override
    public String toString() {
        return "Sessao{" +
                "filme=" + filme +
                ", sala=" + sala +
                ", horario=" + horario +
                '}';
    }
}
