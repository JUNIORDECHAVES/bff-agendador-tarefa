package com.org.bff_agendador_tarefa.business;

import com.org.bff_agendador_tarefa.business.dto.in.LoginDTORequest;
import com.org.bff_agendador_tarefa.business.dto.out.TarefaDTOResponse;
import com.org.bff_agendador_tarefa.infrastructure.enums.StatusNotificacaoEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CronService {

    private final EmailService emailService;
    private final TarefaService tarefaService;
    private final UsuarioService usuarioService;

    @Value("${usuario.email}")
    private String email;

    @Value("${usuario.senha}")
    private String senha;

    @Scheduled(cron = "${cron.horario}")
    public void buscaTarefaProximaHora() {
        String token = login(converteParaRequestDTO());
        log.info("Iniciada a busca de tarefas");
        LocalDateTime horaAtual = LocalDateTime.now();
        LocalDateTime horaFutura = LocalDateTime.now().plusHours(1);

        List<TarefaDTOResponse> listaTarefas = tarefaService.buscaTarefasAgendadasPorPeriodo(horaAtual, horaFutura, token);
        log.info("Tarefas encontradas " + listaTarefas);
        listaTarefas.forEach(tarefa -> {
                    emailService.enviaEmail(tarefa);
                    log.info("Email enviado para o usuario " + tarefa.getEmailUsuario());
                    tarefaService.atualizaStatus(StatusNotificacaoEnum.NOTIFICADO, tarefa.getId(), token);
                }
        );
        log.info("Finalizada a busca e notificação de tarefas");
    }

    public String login(LoginDTORequest dto) {
        return usuarioService.loginUsuario(dto);
    }

    public LoginDTORequest converteParaRequestDTO() {
        return LoginDTORequest.builder()
                .email(email)
                .senha(senha)
                .build();
    }

}


