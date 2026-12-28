package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DescontoSolidario implements PoliticaDesconto{

    private static final BigDecimal descontoSolidario = BigDecimal.valueOf(15);

    @Override
    public BigDecimal aplicar(BigDecimal valorTotal) {
        if(valorTotal == null || valorTotal.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Valor total deve ser maior ou igual a 0");
        if(descontoSolidario.compareTo(valorTotal) > 0)
            return BigDecimal.ZERO;
        return valorTotal.subtract(descontoSolidario);
    }
}
