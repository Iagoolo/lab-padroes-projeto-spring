package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.dto.Coordenadas;
import one.digitalinnovation.gof.model.Endereco;

public interface GeocodingService {
    Coordenadas descobrirCoordenadas(Endereco endereco);
}
