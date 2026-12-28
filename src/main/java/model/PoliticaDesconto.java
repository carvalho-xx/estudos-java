package model;

import java.math.BigDecimal;

public interface PoliticaDesconto {
    BigDecimal aplicar(BigDecimal valorTotal);
}
