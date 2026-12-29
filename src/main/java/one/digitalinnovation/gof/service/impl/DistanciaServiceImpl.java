package one.digitalinnovation.gof.service.impl;

import one.digitalinnovation.gof.dto.Coordenadas;
import one.digitalinnovation.gof.service.DistanciaService;
import org.springframework.stereotype.Service;

@Service
public class DistanciaServiceImpl implements DistanciaService {

    private static final double RAIO_TERRA_KM = 6371.0;

    @Override
    public double calcularDistancia(Coordenadas origem, Coordenadas destino) {
        double lat1 = Math.toRadians(origem.getLatitude());
        double lon1 = Math.toRadians(origem.getLongitude());
        double lat2 = Math.toRadians(destino.getLatitude());
        double lon2 = Math.toRadians(destino.getLongitude());

        double deltaLat = lat2 - lat1;
        double deltaLon = lon2 - lon1;

        double a = Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.sin(deltaLon / 2) * Math.sin(deltaLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return RAIO_TERRA_KM * c;
    }
}