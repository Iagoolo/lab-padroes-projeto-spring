package one.digitalinnovation.gof.controller;

import one.digitalinnovation.gof.dto.EncomendaRequest;
import one.digitalinnovation.gof.model.Encomenda;
import one.digitalinnovation.gof.service.EncomendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("encomendas")
public class EncomendaRestController {

    private final EncomendaService encomendaService;

    public EncomendaRestController(EncomendaService encomendaService) {
        this.encomendaService = encomendaService;
    }

    @GetMapping
    public ResponseEntity<Iterable<Encomenda>> buscarTodos() {
        return ResponseEntity.ok(encomendaService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Encomenda> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(encomendaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Encomenda> inserir(@RequestBody EncomendaRequest encomendaRequest) {
        Encomenda encomenda = encomendaService.criarEncomenda(encomendaRequest.getClienteId(), encomendaRequest.getCepOrigem(), encomendaRequest.getPeso(), encomendaRequest.getTipoFrete());
        return ResponseEntity.status(HttpStatus.CREATED).body(encomenda);
    }
}
