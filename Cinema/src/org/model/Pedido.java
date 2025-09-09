package org.model;

public class Pedido {
    private int codigoPedido;
    private Cliente cliente;
    private Sessao sessao;
    private Funcionario funcionario;
    private Ingresso ingresso;

    public Pedido() {
        this.codigoPedido = 0;
        this.cliente = new Cliente();
        this.sessao = new Sessao();
        this.funcionario = new Funcionario();
        this.ingresso = new Ingresso();
    }

    public Pedido(int codigoPedido, Cliente cliente, Sessao sessao, Funcionario funcionario, Ingresso ingresso) {
        this.codigoPedido = codigoPedido;
        this.cliente = cliente;
        this.sessao = sessao;
        this.funcionario = funcionario;
        this.ingresso = ingresso;
    }

    public int getCodigoPedido() {
        return codigoPedido;
    }

    public void setCodigoPedido(int codigoPedido) {
        this.codigoPedido = codigoPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public Ingresso getIngresso() {
        return ingresso;
    }

    public void setIngresso(Ingresso ingresso) {
        this.ingresso = ingresso;
    }

    public void Pedido(){
        System.out.println("O código do pedido é: "+ codigoPedido);
        System.out.println("O cliente que efetuou o pedido é: "+ cliente);
        System.out.println("O Funcionário responsável pelo pedido é: "+funcionario);
        System.out.println("O pedido se refere a sessão: "+sessao);
        System.out.println("O ingresso a ser comprado é: "+ingresso);
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "codigoPedido=" + codigoPedido +
                ", cliente=" + cliente +
                ", sessao=" + sessao +
                ", funcionario=" + funcionario +
                ", ingresso=" + ingresso +
                '}';
    }
}
