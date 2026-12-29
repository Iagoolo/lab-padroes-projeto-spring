package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.dto.NominatimResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "nominatim", url = "https://nominatim.openstreetmap.org")
public interface NominatimService {
    @GetMapping("/search")
    List<NominatimResponse>  buscarEnderecos(
            @RequestParam("q") String query,
            @RequestParam("format") String format,
            @RequestParam("limit") int limit,
            @RequestHeader("User-Agent") String userAgent
    );
}
