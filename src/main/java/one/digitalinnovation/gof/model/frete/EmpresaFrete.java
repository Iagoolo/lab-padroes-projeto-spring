package one.digitalinnovation.gof.model.frete;

import java.math.BigDecimal;

public interface EmpresaFrete {

    BigDecimal valorFrete(double distancia, double pesoEncomenda);
    TipoFrete getTipoFrete();
}