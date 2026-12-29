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
    private Endereco EnderecoOrigem;
    @Enumerated(EnumType.STRING)
    private TipoFrete tipo;
    private BigDecimal valorFrete;
    private Double distancia;

    public Encomenda(double peso, Cliente cliente, Endereco enderecoOrigem, TipoFrete tipo, BigDecimal valorFrete, Double distancia) {
        this.peso = peso;
        this.cliente = cliente;
        EnderecoOrigem = enderecoOrigem;
        this.tipo = tipo;
        this.valorFrete = valorFrete;
        this.distancia = distancia;
    }

    public Encomenda() {}

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setEnderecoOrigem(Endereco enderecoOrigem) {
        this.EnderecoOrigem = enderecoOrigem;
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

    public Endereco getEnderecoOrigem() {
        return EnderecoOrigem;
    }

    public TipoFrete getTipo() {
        return tipo;
    }

    public void setTipo(TipoFrete tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getValorFrete() {
        return valorFrete;
    }

    public void setValorFrete(BigDecimal valorFrete) {
        this.valorFrete = valorFrete;
    }

    public Double getDistancia() {
        return distancia;
    }

    public void setDistancia(Double distancia) {
        this.distancia = distancia;
    }
}
