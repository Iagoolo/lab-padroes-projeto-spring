package one.digitalinnovation.gof.model.frete;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class Express implements EmpresaFrete {
    @Override
    public BigDecimal valorFrete(double distancia, double pesoEncomenda) {
        return BigDecimal.valueOf(((distancia) / 80 * pesoEncomenda));
    }

    @Override
    public TipoFrete getTipoFrete() {
        return TipoFrete.EXPRESS;
    }

}
