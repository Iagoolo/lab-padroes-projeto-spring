package one.digitalinnovation.gof.service.impl;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.Encomenda;
import one.digitalinnovation.gof.model.Endereco;
import one.digitalinnovation.gof.model.frete.EmpresaFrete;
import one.digitalinnovation.gof.model.frete.TipoFrete;
import one.digitalinnovation.gof.repository.ClienteRepository;
import one.digitalinnovation.gof.repository.EncomendaRepository;
import one.digitalinnovation.gof.repository.EnderecoRepository;
import one.digitalinnovation.gof.service.DistanciaService;
import one.digitalinnovation.gof.service.EncomendaService;
import one.digitalinnovation.gof.service.GeocodingService;
import one.digitalinnovation.gof.service.ViaCepService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class EncomendaServiceImpl implements EncomendaService {

    private final EncomendaRepository encomendaRepository;
    private final ClienteRepository clienteRepository;
    private final EnderecoRepository enderecoRepository;
    private final ViaCepService viaCepService;
    private final GeocodingService geocodingService;
    private final DistanciaService distanciaService;
    private final Map<TipoFrete, EmpresaFrete> estrategiasFrete;

    public EncomendaServiceImpl(EncomendaRepository encomendaRepository,
                                ClienteRepository clienteRepository,
                                EnderecoRepository enderecoRepository,
                                ViaCepService viaCepService,
                                GeocodingService geocodingService,
                                DistanciaService distanciaService,
                                List<EmpresaFrete> empresaFretes) {

        this.encomendaRepository = encomendaRepository;
        this.clienteRepository = clienteRepository;
        this.enderecoRepository = enderecoRepository;
        this.viaCepService = viaCepService;
        this.geocodingService = geocodingService;
        this.distanciaService = distanciaService;
        this.estrategiasFrete = empresaFretes.stream().collect(Collectors.toMap(EmpresaFrete::getTipoFrete, Function.identity()));
    }

    @Override
    public List<Encomenda> buscarTodos() {
        return encomendaRepository.findAll();
    }

    @Override
    public Encomenda buscarPorId(UUID id) {
        return encomendaRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Encomenda não encontrada"));
    }

    @Override
    public Encomenda criarEncomenda(Long clienteId, String cepOrigem, double peso, TipoFrete tipoFrete) {

        validarEncomenda(clienteId, cepOrigem, peso, tipoFrete);

        Cliente clienteBanco = clienteRepository.findById(clienteId).orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado!"));

        Endereco origemBanco = enderecoRepository.findById(cepOrigem).orElseGet(() -> {
            Endereco novoEndereco = viaCepService.consultarCep(cepOrigem);

            if (novoEndereco == null || novoEndereco.getCep() == null || novoEndereco.getCep().isBlank()){
                throw new IllegalArgumentException("CEP da origem não encontrado");
            }

            return enderecoRepository.save(novoEndereco);
        });

        if (clienteBanco.getEndereco() == null) throw new IllegalArgumentException("Cliente sem endereço cadastrado");

        double distanciaKm = distanciaService.calcularDistancia(geocodingService.descobrirCoordenadas(origemBanco), geocodingService.descobrirCoordenadas(clienteBanco.getEndereco()));

        EmpresaFrete estrategia = estrategiasFrete.get(tipoFrete);
        if (estrategia ==  null) throw new IllegalArgumentException("Tipo de Frete não encontrado");

        BigDecimal valorFrete = estrategia.valorFrete(distanciaKm, peso);

        double distanciaArredondada = BigDecimal.valueOf(distanciaKm).setScale(2, RoundingMode.HALF_UP).doubleValue();
        return encomendaRepository.save(new Encomenda(peso, clienteBanco, origemBanco, tipoFrete, valorFrete, distanciaArredondada));
    }

    private void validarEncomenda(Long clienteId, String cepOrigem, double peso, TipoFrete tipoFrete) {
        if (peso <= 0) throw new IllegalArgumentException("Peso não pode ser igual ou menor que 0");

        if (tipoFrete == null) throw new IllegalArgumentException("Tipo de Frete não pode ser vazio");

        if (clienteId == null) throw new IllegalArgumentException("ID do cliente não pode ser vazio");

        if (cepOrigem == null || cepOrigem.isBlank()) throw new IllegalArgumentException("Endereço de Origem não pode ser vazio");
    }
}
