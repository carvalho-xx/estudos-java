package model.exceptions;

public class QuantidadeDeIngressosInsuficiente extends RuntimeException {
    public QuantidadeDeIngressosInsuficiente() {
            super("QUANTIDADE DE INGRESSOS DISPONÍVES INSUFICIENTE");
    }
}
