package br.com.modelodeviagens.modelo_de_viagens.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import br.com.modelodeviagens.modelo_de_viagens.model.manutencao;
import java.util.List;

@Repository
public interface ManutencaoRepository extends JpaRepository<manutencao, Long> {

    // 3. Cronograma de Manutenção: Listagem das próximas 5 manutenções
	
    @Query(value = "SELECT * FROM manutencoes ORDER BY data_inicio ASC LIMIT 5", nativeQuery = true)
    	List<manutencao> obterProximasManutencoes();

    // 5. Projeção Financeira: Soma do custo estimado em manutenções para o mês atual
    
    @Query(value = "SELECT SUM(custo_estimado) FROM manutencoes WHERE MONTH(data_inicio) = MONTH(CURRENT_DATE()) AND YEAR(data_inicio) = YEAR(CURRENT_DATE())", nativeQuery = true)
    	Double obterProjecaoFinanceira();
}