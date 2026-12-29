package one.digitalinnovation.gof.model.frete;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class Correios implements EmpresaFrete {
    @Override
    public BigDecimal valorFrete(double distancia, double pesoEncomenda) {
        return BigDecimal.valueOf((distancia / 100) * pesoEncomenda);
    }

    @Override
    public TipoFrete getTipoFrete() {
        return TipoFrete.CORREIOS;
    }
}