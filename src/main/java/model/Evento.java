package model;

public class Evento {

    private final String nome;
    private final Integer capacidadeTotal;
    private Integer ingressosVendidos;

    public Evento(String nome, Integer capacidadeTotal){

        if(nome == null || capacidadeTotal <= 0)
            throw new IllegalArgumentException("NOME PRECISA SER DIFERENTE DE NULL E CAPACIDADE MAIOR QUE 0");
        this.nome = nome;
        this.capacidadeTotal = capacidadeTotal;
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

}
