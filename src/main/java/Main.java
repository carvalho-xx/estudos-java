import model.*;
import model.exceptions.QuantidadeDeIngressosInsuficienteException;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        try {
            Evento eventoA = new Evento("Expocap", 100);
            PoliticaDesconto politicaA = new DescontoEstudante();
            PoliticaDesconto politicaB = new DescontoSolidario();
            PedidoReserva reservaEstudante = new PedidoReserva(eventoA, politicaA, BigDecimal.valueOf(10));
            PedidoReserva reservaSolidaria = new PedidoReserva(eventoA, politicaB, BigDecimal.valueOf(10));
            int qtd = 50;

            System.out.println("Quantidade de ingressos: " + qtd);
            System.out.println("Nome do Evento: " + eventoA.getNome());
            System.out.println("Quantidade de ingressos disponíveis: " + eventoA.getIngressosDisponiveis());
            System.out.println("Comprando com desconto de estudante" + qtd + " ingressos ---");
            BigDecimal valorComDesconto = reservaEstudante.comprarIngressos(qtd);
            System.out.println("Valor com desconto: " + valorComDesconto.toString());
            System.out.println("Quantidade de ingressos disponíveis: " + eventoA.getIngressosDisponiveis());
            System.out.println("Comprando com desconto solidário " + 1 + " ingresso ---");
            valorComDesconto = reservaSolidaria.comprarIngressos(1);
            System.out.println("Valor com desconto: " + valorComDesconto.toString());
            System.out.println("Quantidade de ingressos disponíveis: " + eventoA.getIngressosDisponiveis());
        }
        catch (QuantidadeDeIngressosInsuficienteException e){
            System.out.println(e.getMessage());
        }
    }

}
