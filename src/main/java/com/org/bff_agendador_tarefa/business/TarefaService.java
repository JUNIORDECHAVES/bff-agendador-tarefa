package com.org.bff_agendador_tarefa.business;


import com.org.bff_agendador_tarefa.business.dto.in.TarefaDTORequest;
import com.org.bff_agendador_tarefa.business.dto.out.TarefaDTOResponse;
import com.org.bff_agendador_tarefa.infrastructure.client.TarefaClient;
import com.org.bff_agendador_tarefa.infrastructure.enums.StatusNotificacaoEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaClient tarefaClient;


    public TarefaDTOResponse gravarTarefa(String token, TarefaDTORequest dto) {

        return tarefaClient.gravarTarefa(dto, token);
    }

    public List<TarefaDTOResponse> buscaTarefasAgendadasPorPeriodo
            (LocalDateTime dataInicial, LocalDateTime dataFinal, String token) {
        return tarefaClient.buscaListaTarefasPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<TarefaDTOResponse> buscaTarefasAgendadasPorEmail(String token) {
        return tarefaClient.buscaListaTarefasPorEmail(token);
    }

    public void deletaTarefaPorId(String id, String token) {
        tarefaClient.deletaTarefaPorId(id, token);
    }

    public TarefaDTOResponse atualizaStatus(StatusNotificacaoEnum status, String id, String token) {
        return tarefaClient.atualizaStatusNotificacao(status, id, token);
    }

    public TarefaDTOResponse atualizarTarefa(TarefaDTORequest dto, String id, String token) {
        return tarefaClient.updateTarefa(dto, id, token);
    }

}
