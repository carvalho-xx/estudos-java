package model;

import java.math.BigDecimal;

public class PedidoReserva {

    private Evento evento;
    private PoliticaDesconto desconto;
    private BigDecimal precoUnitario;

    public PedidoReserva(Evento evento, PoliticaDesconto desconto, BigDecimal precoUnitario){

        if(precoUnitario.doubleValue() <= 0)
            throw new IllegalArgumentException("PRECO UNITARIO DEVE SER MAIOR QUE 0");
        this.evento = evento;
        this.desconto = desconto;
        this.precoUnitario = precoUnitario;
    }

    public BigDecimal comprarIngressos(int qtd){
        evento.reservar(qtd);
        BigDecimal valorTotal = precoUnitario.multiply(BigDecimal.valueOf(qtd));
        return desconto.aplicar(valorTotal);
    }

}
