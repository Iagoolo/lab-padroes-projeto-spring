package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.Encomenda;
import one.digitalinnovation.gof.model.Endereco;
import one.digitalinnovation.gof.model.frete.TipoFrete;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface EncomendaService {

    List<Encomenda> buscarTodos();

    Encomenda buscarPorId(UUID id);

    Encomenda criarEncomenda(Long clienteId,
                             String cepOrigem,
                             double peso,
                             TipoFrete tipoFrete
    );
}
