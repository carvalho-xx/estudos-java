package model.exceptions;

public class QuantidadeDeIngressosInsuficienteException extends RuntimeException {
    public QuantidadeDeIngressosInsuficienteException() {
            super("QUANTIDADE DE INGRESSOS DISPONÍVEIS INSUFICIENTE");
    }
}
