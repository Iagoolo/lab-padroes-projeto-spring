package one.digitalinnovation.gof.dto;

import one.digitalinnovation.gof.model.frete.TipoFrete;

import java.util.UUID;

public class EncomendaRequest {
    private final Long clienteId;
    private final String cepOrigem;
    private final double peso;
    private final TipoFrete tipoFrete;

    public EncomendaRequest(Long clienteId, String cepOrigem, double peso, TipoFrete tipoFrete) {
        this.clienteId = clienteId;
        this.cepOrigem = cepOrigem;
        this.peso = peso;
        this.tipoFrete = tipoFrete;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public String getCepOrigem() {
        return cepOrigem;
    }

    public double getPeso() {
        return peso;
    }

    public TipoFrete getTipoFrete() {
        return tipoFrete;
    }
}
