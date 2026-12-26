package model;

import java.math.BigDecimal;

public class PoliticaDesconto {

    private final BigDecimal desconto;

    public PoliticaDesconto(BigDecimal desconto){
        if(desconto.doubleValue() <= 0)
            throw new IllegalArgumentException("Desconto deve ser maior que 0");
        this.desconto = desconto;
    }

    private BigDecimal getDesconto() {
        return desconto;
    }

    public BigDecimal aplicar(BigDecimal valorTotal){
        BigDecimal valorDescontado = valorTotal.multiply(this.getDesconto());
        return valorTotal.subtract(valorDescontado);
    }

}
