package br.com.modelodeviagens.modelo_de_viagens.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "manutencoes")
public class manutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "veiculo_id")
    private veiculo veiculo;

    private LocalDate dataInicio;
    private LocalDate dataFinalizacao;
    private String tipoServico;
    private Double custoEstimado;
    private String status;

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
    
    public LocalDate getDataInicio() { 
    	return dataInicio; 
    }
    
    public void setDataInicio(LocalDate dataInicio) { 
    	this.dataInicio = dataInicio; 
    }
    
    public LocalDate getDataFinalizacao() { 
    	return dataFinalizacao; 
    }
    
    public void setDataFinalizacao(LocalDate dataFinalizacao) { 
    	this.dataFinalizacao = dataFinalizacao; 
    }
    
    public String getTipoServico() {
    	return tipoServico; 
    }
    
    public void setTipoServico(String tipoServico) { 
    	this.tipoServico = tipoServico; 
    }
    
    public Double getCustoEstimado() { 
    	return custoEstimado; 
    }
    
    public void setCustoEstimado(Double custoEstimado) { 
    	this.custoEstimado = custoEstimado; 
    }
    
    public String getStatus() { 
    	return status; 
    }
    
    public void setStatus(String status) { 
    	this.status = status; 
    }
    
}