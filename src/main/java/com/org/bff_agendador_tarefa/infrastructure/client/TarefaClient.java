package com.org.bff_agendador_tarefa.infrastructure.client;

import com.org.bff_agendador_tarefa.business.dto.in.TarefaDTORequest;
import com.org.bff_agendador_tarefa.business.dto.out.TarefaDTOResponse;
import com.org.bff_agendador_tarefa.infrastructure.enums.StatusNotificacaoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendador-tarefa", url = "${agendador-tarefa.url}")
public interface TarefaClient {

    @PostMapping
    TarefaDTOResponse gravarTarefa(@RequestBody TarefaDTORequest dto, @RequestHeader("Authorization") String token);

    @GetMapping("/eventos")
    List<TarefaDTOResponse> buscaListaTarefasPorPeriodo
            (@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
             @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
             @RequestHeader("Authorization") String token
            );

    @GetMapping
    List<TarefaDTOResponse> buscaListaTarefasPorEmail(@RequestHeader("Authorization") String token);

    @DeleteMapping
    void deletaTarefaPorId(@RequestParam("id") String id,
                           @RequestHeader("Authorization") String token
                           );

    @PatchMapping
    TarefaDTOResponse atualizaStatusNotificacao
            (@RequestParam("status") StatusNotificacaoEnum status,
             @RequestParam("id") String id,
             @RequestHeader("Authorization") String token
            );

    @PutMapping
    TarefaDTOResponse updateTarefa(@RequestBody TarefaDTORequest dto,
                                  @RequestParam("id") String id,
                                  @RequestHeader("Authorization") String token
    );
}
