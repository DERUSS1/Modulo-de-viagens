package br.com.modelodeviagens.modelo_de_viagens.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import br.com.modelodeviagens.modelo_de_viagens.model.viagens;
import java.util.List;

@Repository
public interface ViagemRepository extends JpaRepository<viagens, Long> {

    // 1. Total de KM percorrido
	
    @Query(value = "SELECT SUM(km_percorrida) FROM viagens", nativeQuery = true)
    	Double obterTotalKm();

    // 2. Volume por Categoria (Leve vs Pesado)
    
    @Query(value = "SELECT v.tipo, COUNT(vi.id) FROM viagens vi JOIN veiculos v ON vi.veiculo_id = v.id GROUP BY v.tipo", nativeQuery = true)
    	List<Object[]> obterVolumePorCategoria();

    // 4. Ranking de Utilização (Veículos com maior KM acumulada)
    	
    @Query(value = "SELECT v.modelo, SUM(vi.km_percorrida) as total_km FROM viagens vi JOIN veiculos v ON vi.veiculo_id = v.id GROUP BY v.modelo ORDER BY total_km DESC", nativeQuery = true)
    	List<Object[]> obterRankingUtilizacao();
}