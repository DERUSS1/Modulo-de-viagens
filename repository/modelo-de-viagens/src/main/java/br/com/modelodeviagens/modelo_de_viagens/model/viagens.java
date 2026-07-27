package br.com.modelodeviagens.modelo_de_viagens.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "viagens")
public class viagens {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "veiculo_id")
    private veiculo veiculo;

    private LocalDateTime dataSaida;
    private LocalDateTime dataChegada;
    private String origem;
    private String destino;
    private Double kmPercorrida;

    // Getters e Setters
    public Long getId() {
    	return id; 
    }
    
    public void setId(Long id) {
    	this.id = id; 
    }
    
    public veiculo getVeiculo() { 
    	return veiculo; 
    }
    
    public void setVeiculo(veiculo veiculo) {
    	this.veiculo = veiculo; 
    }
    
    public LocalDateTime getDataSaida() {
    	return dataSaida; 
    }
    
    public void setDataSaida(LocalDateTime dataSaida) {
    	this.dataSaida = dataSaida; 
    }
    
    public LocalDateTime getDataChegada() { 
    	return dataChegada; 
    }
    
    public void setDataChegada(LocalDateTime dataChegada) { 
    	this.dataChegada = dataChegada; 
    }
    
    public String getOrigem() {
    	return origem; 
    }
    
    public void setOrigem(String origem) { 
    	this.origem = origem; 
    }
    
    public String getDestino() {
    	return destino; 
    }
    
    public void setDestino(String destino) {
    	this.destino = destino; 
    }
    
    public Double getKmPercorrida() {
    	return kmPercorrida; 
    }
    
    public void setKmPercorrida(Double kmPercorrida) {
    	this.kmPercorrida = kmPercorrida;
    }
    
}