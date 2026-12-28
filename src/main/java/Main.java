import model.DescontoEstudante;
import model.Evento;
import model.PedidoReserva;
import model.PoliticaDesconto;
import model.exceptions.QuantidadeDeIngressosInsuficienteException;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        try {
            Evento eventoA = new Evento("Expocap", 100);
            PoliticaDesconto politicaA = new DescontoEstudante();
            PedidoReserva reserva = new PedidoReserva(eventoA, politicaA, BigDecimal.valueOf(10));
            int qtd = 50;


            System.out.println("Quantidade de ingressos: " + qtd);
            System.out.println("Nome do Evento: " + eventoA.getNome());
            System.out.println("Quantidade de ingressos disponíveis: " + eventoA.getIngressosDisponiveis());
            System.out.println("Comprando " + qtd + " ingressos ---");
            BigDecimal valorComDesconto = reserva.comprarIngressos(qtd);
            System.out.println("Valor com desconto: " + valorComDesconto.toString());
            System.out.println("Quantidade de ingressos disponíveis: " + eventoA.getIngressosDisponiveis());
            System.out.println("Comprando " + (qtd + 1) + " ingressos ---");
            valorComDesconto = reserva.comprarIngressos(qtd + 1);
        }
        catch (QuantidadeDeIngressosInsuficienteException e){
            System.out.println(e.getMessage());
        }
    }

}
