document.addEventListener("DOMContentLoaded", function() {
    fetch('http://localhost:8080/dashboard/metricas')
        .then(response => response.json())
        .then(data => {
            console.log("Métricas recebidas:", data);

            // 1. Total de KM
            document.getElementById('total-km').innerText = data.totalKm ? data.totalKm.toLocaleString() + " km" : "0 km";

            // 2. Projeção Financeira
            document.getElementById('projecao-financeira').innerText = data.projecaoFinanceira 
                ? "R$ " + data.projecaoFinanceira.toLocaleString('pt-BR', { minimumFractionDigits: 2 }) 
                : "R$ 0,00";

            // 3. Próximas Manutenções
            const tbody = document.getElementById('tabela-manutencoes');
            tbody.innerHTML = "";
            
            if (data.proximasManutencoes && data.proximasManutencoes.length > 0) {
                data.proximasManutencoes.forEach(m => {
                    let modeloVeiculo = m.veiculo ? m.veiculo.modelo : 'N/A';
                    let linha = `<tr>
                        <td>${modeloVeiculo}</td>
                        <td>${m.tipoServico}</td>
                        <td>${m.dataInicio}</td>
                        <td>R$ ${m.custoEstimado ? m.custoEstimado.toFixed(2) : '0.00'}</td>
                    </tr>`;
                    tbody.innerHTML += linha;
                });
            } else {
                tbody.innerHTML = `<tr><td colspan="4" class="text-center">Nenhuma manutenção futura encontrada.</td></tr>`;
            }

            // 4. Volume por Categoria
            const listaCategoria = document.getElementById('lista-categoria');
            listaCategoria.innerHTML = "";
            if (data.volumePorCategoria && data.volumePorCategoria.length > 0) {
                data.volumePorCategoria.forEach(item => {
                    let tipo = item[0];
                    let qtdViagens = item[1];
                    listaCategoria.innerHTML += `<li class="list-group-item d-flex justify-content-between align-items-center">
                        Categoria: <strong>${tipo}</strong>
                        <span class="badge bg-primary rounded-pill">${qtdViagens} viagens</span>
                    </li>`;
                });
            } else {
                listaCategoria.innerHTML = `<li class="list-group-item text-center">Nenhum dado encontrado.</li>`;
            }

            // 5. Ranking de Utilização
            const listaRanking = document.getElementById('lista-ranking');
            listaRanking.innerHTML = "";
            if (data.rankingUtilizacao && data.rankingUtilizacao.length > 0) {
                data.rankingUtilizacao.forEach(item => {
                    let modelo = item[0];
                    let kmTotal = item[1];
                    listaRanking.innerHTML += `<li class="list-group-item d-flex justify-content-between align-items-center">
                        ${modelo}
                        <span class="badge bg-success rounded-pill">${Number(kmTotal).toLocaleString()} km</span>
                    </li>`;
                });
            } else {
                listaRanking.innerHTML = `<li class="list-group-item text-center">Nenhum dado encontrado.</li>`;
            }

        })
        .catch(error => {
            console.error('Erro ao carregar as métricas:', error);
        });
});