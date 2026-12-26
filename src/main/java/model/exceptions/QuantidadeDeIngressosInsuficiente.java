package model.exceptions;

public class QuantidadeDeIngressosInsuficiente extends RuntimeException {
  public QuantidadeDeIngressosInsuficiente(String message) {
    super(message);
  }
}
