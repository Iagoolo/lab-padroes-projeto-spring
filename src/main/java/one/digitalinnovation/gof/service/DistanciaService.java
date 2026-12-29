package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.dto.Coordenadas;

public interface DistanciaService {
    double calcularDistancia(Coordenadas origem, Coordenadas destino);
}
