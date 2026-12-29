package one.digitalinnovation.gof.model;

import one.digitalinnovation.gof.model.frete.TipoFrete;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
public class Encomenda {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID numeroSerie;
    private double peso;
    @ManyToOne
    private Cliente cliente;
    @ManyToOne
    private Endereco EnderecoDestino;
    @Enumerated(EnumType.STRING)
    private TipoFrete tipo;
    private BigDecimal valorFrete;
    private double distancia;

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Endereco getEnderecoDestino() {
        return EnderecoDestino;
    }

    public void setEnderecoDestino(Endereco enderecoDestino) {
        this.EnderecoDestino = enderecoDestino;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public UUID getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(UUID numeroSerie) {
        this.numeroSerie = numeroSerie;
    }
}
