package br.com.modelodeviagens.modelo_de_viagens.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.modelodeviagens.modelo_de_viagens.DAO.ManutencaoRepository;
import br.com.modelodeviagens.modelo_de_viagens.DAO.ViagemRepository;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private ViagemRepository viagemRepository;

    @Autowired
    private ManutencaoRepository manutencaoRepository;

    @GetMapping("/metricas")
    public Map<String, Object> obterMetricas() {
        Map<String, Object> metricas = new HashMap<>();

        metricas.put("totalKm", viagemRepository.obterTotalKm());
        
        metricas.put("volumePorCategoria", viagemRepository.obterVolumePorCategoria());
        
        metricas.put("rankingUtilizacao", viagemRepository.obterRankingUtilizacao());
        
        metricas.put("proximasManutencoes", manutencaoRepository.obterProximasManutencoes());
      
        metricas.put("projecaoFinanceira", manutencaoRepository.obterProjecaoFinanceira());

        return metricas;
    }
}