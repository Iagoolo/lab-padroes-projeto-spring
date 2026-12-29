package one.digitalinnovation.gof.service.impl;

import one.digitalinnovation.gof.dto.Coordenadas;
import one.digitalinnovation.gof.dto.NominatimResponse;
import one.digitalinnovation.gof.model.Endereco;
import one.digitalinnovation.gof.service.GeocodingService;
import one.digitalinnovation.gof.service.NominatimService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.StringJoiner;

@Service
public class GeocodingServiceImpl implements GeocodingService {

    private final NominatimService nominatimService;
    private static final String USER_AGENT = "lab-padroes-projeto-spring/1.0 (teste@gmail.com)";

    public GeocodingServiceImpl(NominatimService nominatimService) {
        this.nominatimService = nominatimService;
    }

    @Override
    public Coordenadas descobrirCoordenadas(Endereco endereco) {

        if (endereco == null){
            throw new IllegalStateException("Endereço vazio");
        }

        String query = montarQuery(endereco, true);

        List<NominatimResponse> lista = nominatimService.buscarEnderecos(query, "json", 1, USER_AGENT);

        if (lista == null || lista.isEmpty()) {
            if (endereco.getLogradouro() == null || endereco.getLogradouro().isBlank()) {
                throw new IllegalStateException ("Endereço não encontrado");
            }

            query = montarQuery(endereco, false);
            lista = nominatimService.buscarEnderecos(query, "json", 1, USER_AGENT);

            if (lista == null || lista.isEmpty()) {
                throw new IllegalStateException ("Endereço não encontrado");
            }
        }

        String lat = lista.get(0).getLat();
        String lon = lista.get(0).getLon();

        if (lat == null || lon == null || lat.isBlank() || lon.isBlank()) {
            throw new IllegalArgumentException("Coordenadas não encontradas!");
        }

        return new Coordenadas(Double.parseDouble(lat), Double.parseDouble(lon));
    }

    private String montarQuery (Endereco endereco, boolean temLogradouro) {
        StringJoiner query = new StringJoiner(", ");

        String logradouro = endereco.getLogradouro();
        if (logradouro != null && !logradouro.isBlank() && temLogradouro) {
            query.add(logradouro);
        }

        String localidade = endereco.getLocalidade();
        if (localidade != null && !localidade.isBlank()) {
            query.add(localidade);
        }

        String uf = endereco.getUf();
        if (uf != null && !uf.isBlank()) {
            query.add(uf);
        }

        query.add("Brasil");

        return query.toString();
    }
}