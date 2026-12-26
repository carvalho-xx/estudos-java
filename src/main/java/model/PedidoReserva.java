package model;

import java.math.BigDecimal;

public class PedidoReserva {

    private final Evento evento;
    private final PoliticaDesconto desconto;
    private final BigDecimal precoUnitario;

    public PedidoReserva(Evento evento, PoliticaDesconto desconto, BigDecimal precoUnitario){
        if(evento == null ||
                desconto == null ||
                precoUnitario == null ||
                precoUnitario.compareTo(BigDecimal.ZERO) <= 0)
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
