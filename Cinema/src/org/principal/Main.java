package org.principal;

import org.model.*;

import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Ana", "12345678978");
        Funcionario funcionario1 = new Funcionario("Adrian", "98765432198");
        Filmes filme1 = new Filmes("A volta dos que não foram", LocalTime.of(2,50));
        Ingresso ingresso1 = new Ingresso(EnumIngresso.INGRESSO_INTEIRA, 2, 0, filme1, 20.00);
        Salas sala1 = new Salas(1,30);
        Sessao sessao1 = new Sessao(filme1, sala1, LocalTime.of(15,10));

        Pedido pedido1 = new Pedido(1, cliente1, sessao1, funcionario1, ingresso1);
        System.out.println("Pedido: "+pedido1);
    }
}