package com.org.bff_agendador_tarefa.infrastructure.client;

import com.org.bff_agendador_tarefa.business.dto.in.EnderecoDTORequest;
import com.org.bff_agendador_tarefa.business.dto.in.LoginDTORequest;
import com.org.bff_agendador_tarefa.business.dto.in.TelefoneDTORequest;
import com.org.bff_agendador_tarefa.business.dto.in.UsuarioDTORequest;
import com.org.bff_agendador_tarefa.business.dto.out.EnderecoDTOResponse;
import com.org.bff_agendador_tarefa.business.dto.out.TelefoneDTOResponse;
import com.org.bff_agendador_tarefa.business.dto.out.UsuarioDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @GetMapping
    UsuarioDTOResponse buscarUsuarioPorEmail(@RequestParam("email") String email,
                                            @RequestHeader("Authorization") String token);

    @PostMapping
    UsuarioDTOResponse salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO);

    @PostMapping("/login")
    String login(@RequestBody LoginDTORequest usuarioDTO);

    @DeleteMapping("/{email}")
    Void deletaUsuarioPorEmail(@PathVariable String email,
                               @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDTOResponse atualizaDadosUsuario(@RequestBody UsuarioDTORequest dto,
                                            @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoDTOResponse atualizaDadosEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                              @RequestParam("id") Long id,
                                              @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelefoneDTOResponse atualizaDadosTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                              @RequestParam("id") Long id,
                                              @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoDTOResponse cadastraEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                        @RequestHeader("Authorization") String token);

    @PostMapping("/telefone")
    TelefoneDTOResponse cadastraTelefone
            (@RequestBody TelefoneDTORequest telefoneDTO, @RequestHeader("Authorization") String token);
}
