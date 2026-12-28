package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DescontoEstudante implements PoliticaDesconto{

    private static final BigDecimal desconto = BigDecimal.valueOf(0.5);

    @Override
    public BigDecimal aplicar(BigDecimal valorTotal) {
        if(valorTotal == null || valorTotal.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Valor total deve ser maior ou igual a 0");
        BigDecimal valorDescontado = valorTotal.multiply(desconto);
        return valorTotal.subtract(valorDescontado).setScale(2, RoundingMode.HALF_UP);
    }
}
