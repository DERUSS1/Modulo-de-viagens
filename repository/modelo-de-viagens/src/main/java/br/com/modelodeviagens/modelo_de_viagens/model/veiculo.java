package br.com.modelodeviagens.modelo_de_viagens.model;

import jakarta.persistence.*;

@Entity
@Table(name = "veiculos")
public class veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String placa;
    private String modelo;
    private String tipo;
    private Integer ano;

    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getPlaca() { 
        return placa; 
    }
    
    public void setPlaca(String placa) { 
        this.placa = placa; 
    }
    
    public String getModelo() { 
        return modelo; 
    }

    public void setModelo(String modelo) { 
        this.modelo = modelo; 
    }
    
    public String getTipo() { 
        return tipo; 
    }
    
    public void setTipo(String tipo) { 
        this.tipo = tipo; 
    }
    
    public Integer getAno() { 
        return ano; 
    }
    
    public void setAno(Integer ano) { 
        this.ano = ano; 
    }
    
}
