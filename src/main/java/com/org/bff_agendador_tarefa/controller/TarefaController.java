package com.org.bff_agendador_tarefa.controller;

import com.org.bff_agendador_tarefa.business.TarefaService;
import com.org.bff_agendador_tarefa.business.dto.in.TarefaDTORequest;
import com.org.bff_agendador_tarefa.business.dto.out.TarefaDTOResponse;
import com.org.bff_agendador_tarefa.infrastructure.enums.StatusNotificacaoEnum;
import com.org.bff_agendador_tarefa.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
@Tag(name = "tarefas", description = "Cadastra tarefas dos usuários")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TarefaController {

    private final TarefaService tarefaService;

    @PostMapping
    @Operation(summary = "Grava a tarefa do usuário", description = "Cria uma tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefa criada com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public TarefaDTOResponse gravarTarefa(@RequestBody TarefaDTORequest dto, @RequestHeader(name = "Authorization", required= false) String token) {
        return tarefaService.gravarTarefa(token, dto);
    }

    @GetMapping("/eventos")
    @Operation(summary = "Busca lista de tarefas por periodo",
            description = "Busca listas de tarefas por periodo especificos que o usuário esta procurando")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public List<TarefaDTOResponse> buscaListaTarefasPorPeriodo
            (@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
             @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
             @RequestHeader(name = "Authorization", required= false) String token
            ) {
        return tarefaService.buscaTarefasAgendadasPorPeriodo(dataInicial, dataFinal, token);
    }

    @GetMapping
    @Operation(summary = "Busca lista de tarefas por Email", description = "busca as tarefas do usuário pelo email")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public List<TarefaDTOResponse> buscaListaTarefasPorEmail(@RequestHeader(name = "Authorization", required= false) String token) {
        return tarefaService.buscaTarefasAgendadasPorEmail(token);
    }

    @DeleteMapping
    @Operation(summary = "Deleta tarefa de usuário por id", description = "deleta a tarefa do usuário pelo id")
    @ApiResponse(responseCode = "200", description = "Tarefa deletada com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public void deletaTarefaPorId(@RequestParam("id") String id,
                                                  @RequestHeader(name = "Authorization", required= false) String token) {
        tarefaService.deletaTarefaPorId(id, token);
    }

    @PatchMapping
    @Operation(summary = "Atualiza estatus de notificação",
            description = "Atualiza o estatus da notificação da mensagem pelo id")
    @ApiResponse(responseCode = "200", description = "Estatus atualizado com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public TarefaDTOResponse atualizaStatusNotificacao
            (@RequestParam("status") StatusNotificacaoEnum status,
             @RequestParam("id") String id,
             @RequestHeader(name = "Authorization", required= false) String token
            ) {
        return tarefaService.atualizaStatus(status, id, token);
    }

    @PutMapping
    @Operation(summary = "Atualiza tarefa do usuario", description = "Atualiza ou edita a tarefa do usuario pelo id")
    @ApiResponse(responseCode = "200", description = "Tarefa atualizada com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public TarefaDTOResponse updateTarefa(@RequestBody TarefaDTORequest dto,
                                         @RequestParam("id") String id,
                                         @RequestHeader(name = "Authorization", required= false) String token
    ) {
        return tarefaService.atualizarTarefa(dto, id, token);
    }


}
