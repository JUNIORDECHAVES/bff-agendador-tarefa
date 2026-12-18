package com.org.bff_agendador_tarefa.business;

import com.org.bff_agendador_tarefa.business.dto.out.TarefaDTOResponse;
import com.org.bff_agendador_tarefa.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class EmailService {

 private final EmailClient emailClient;

    public void enviaEmail(TarefaDTOResponse dto) {
        emailClient.enviarEmail(dto);
    }

}