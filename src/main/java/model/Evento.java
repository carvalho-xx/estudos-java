package model;

import model.exceptions.QuantidadeDeIngressosInsuficiente;

public class Evento {

    private final String nome;
    private final int capacidadeTotal;
    private int ingressosVendidos;

    public Evento(String nome, Integer capacidadeTotal){

        if(nome == null || nome.isBlank() || capacidadeTotal <= 0)
            throw new IllegalArgumentException("NOME PRECISA SER DIFERENTE DE NULL E CAPACIDADE MAIOR QUE 0");
        this.nome = nome;
        this.capacidadeTotal = capacidadeTotal;
        this.ingressosVendidos = 0;
    }

    public String getNome() {
        return nome;
    }

    public Integer getCapacidadeTotal() {
        return capacidadeTotal;
    }

    public Integer getIngressosVendidos() {
        return ingressosVendidos;
    }

    public Integer getIngressosDisponíveis(){
        return this.getCapacidadeTotal() - this.getIngressosVendidos();
    }

    public void reservar(int quantidade){
        if(quantidade <= 0)
            throw new IllegalArgumentException("QUANTIDADE DE RESERVA DEVE SER MAIOR QUE 0");
        if(quantidade > this.getIngressosDisponíveis())
            throw new QuantidadeDeIngressosInsuficiente();
        this.ingressosVendidos += quantidade;
    }

}
