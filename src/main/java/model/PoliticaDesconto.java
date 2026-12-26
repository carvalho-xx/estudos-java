package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PoliticaDesconto {

    private final BigDecimal desconto;

    public PoliticaDesconto(BigDecimal desconto){
        if(desconto == null || desconto.compareTo(BigDecimal.ZERO) < 0 || desconto.compareTo(BigDecimal.ONE) > 0)
            throw new IllegalArgumentException("Desconto deve estar entre 0 e 1");
        this.desconto = desconto;
    }

    private BigDecimal getDesconto() {
        return desconto;
    }

    public BigDecimal aplicar(BigDecimal valorTotal){
        if(valorTotal == null || valorTotal.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Valor total deve ser maior ou igual a 0");
        BigDecimal valorDescontado = valorTotal.multiply(this.getDesconto());
        return valorTotal.subtract(valorDescontado).setScale(2, RoundingMode.HALF_UP);
    }

}
