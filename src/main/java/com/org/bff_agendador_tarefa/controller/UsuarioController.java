package com.org.bff_agendador_tarefa.controller;


import com.org.bff_agendador_tarefa.business.UsuarioService;
import com.org.bff_agendador_tarefa.business.dto.in.EnderecoDTORequest;
import com.org.bff_agendador_tarefa.business.dto.in.LoginDTORequest;
import com.org.bff_agendador_tarefa.business.dto.in.TelefoneDTORequest;
import com.org.bff_agendador_tarefa.business.dto.in.UsuarioDTORequest;
import com.org.bff_agendador_tarefa.business.dto.out.EnderecoDTOResponse;
import com.org.bff_agendador_tarefa.business.dto.out.TelefoneDTOResponse;
import com.org.bff_agendador_tarefa.business.dto.out.UsuarioDTOResponse;
import com.org.bff_agendador_tarefa.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@Tag(name = "Usuario", description = "Cadastro e login de usuário")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    @Operation(summary = "Salva usuário", description = "Cria um novo usuário")
    @ApiResponse(responseCode = "200", description = "Usuario salvo com sucesso")
    @ApiResponse(responseCode = "400", description = "Usuario já cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public UsuarioDTOResponse salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO) {
        return usuarioService.salvaUsuario(usuarioDTO);
    }

    @PostMapping("/login")
    @Operation(summary = "Login de usuário", description = "Login do usuário")
    @ApiResponse(responseCode = "200", description = "Usuario logado com sucesso")
    @ApiResponse(responseCode = "401", description = "Credências inválidas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public String login(@RequestBody LoginDTORequest usuarioDTO) {
        return usuarioService.loginUsuario(usuarioDTO);
    }

    @GetMapping
    @Operation(summary = "Buscar dados do usuário por Email",
            description = "Busca os dados do usuário")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuario não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public UsuarioDTOResponse buscarUsuarioPorEmail(@RequestParam("email") String email,
                                                   @RequestHeader(name = "Authorization", required= false) String token
    ) {
        return usuarioService.buscarUsuarioPorEmail(email, token);
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "Deleta usuário por Id", description = "Deleta o usuário")
    @ApiResponse(responseCode = "200", description = "Usuario deletado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuario não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public void deletaUsuarioPorEmail(@PathVariable String email,
                                      @RequestHeader(name = "Authorization", required= false) String token) {
        usuarioService.deletaUsuarioPorEmail(email, token);
    }

    @PutMapping
    @Operation(summary = "Atualizar dados do usuário", description = "Atualiza dados do usuário")
    @ApiResponse(responseCode = "200", description = "Dados Atualizados do usuario salvo com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuario não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public UsuarioDTOResponse atualizaDadosUsuario(@RequestBody UsuarioDTORequest dto,
                                                   @RequestHeader(name = "Authorization", required= false) String token) {
        return usuarioService.atualizaDadosUsuario(token, dto);
    }

    @PutMapping("/endereco")
    @Operation(summary = "Atualizar endereço", description = "Atualiza os dado do endereço")
    @ApiResponse(responseCode = "200", description = "Atualizado endereço com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuario não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public EnderecoDTOResponse atualizaDadosEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                                     @RequestParam("id") Long id,
                                                     @RequestHeader(name = "Authorization", required= false) String token
    ) {
        return usuarioService.atualizaEndereco(id, enderecoDTO, token);
    }

    @PutMapping("/telefone")
    @Operation(summary = "Atualizar dados do telefone", description = "Atualiza dados do telefone do usuario")
    @ApiResponse(responseCode = "200", description = "Dados Atualizados do telefone salvo com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuario não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public TelefoneDTOResponse atualizaDadosTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                                     @RequestParam("id") Long id,
                                                     @RequestHeader(name = "Authorization", required= false) String token
    ) {
        return usuarioService.atualizaTelefone(id, telefoneDTO, token);
    }

    @PostMapping("/endereco")
    @Operation(summary = "salvar endereço", description = "salva endereço do usuario")
    @ApiResponse(responseCode = "200", description = "Endereço salvo com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuario não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public EnderecoDTOResponse cadastraEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                               @RequestHeader(name = "Authorization", required= false) String token
    ) {
        return usuarioService.cadastraEndereco(token, enderecoDTO);
    }

    @PostMapping("/telefone")
    @Operation(summary = "salvar telefone", description = "salva telefone do usuario")
    @ApiResponse(responseCode = "200", description = "telefone salvo com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuario não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public TelefoneDTOResponse cadastraTelefone
            (@RequestBody TelefoneDTORequest telefoneDTO, @RequestHeader(name = "Authorization", required= false) String token) {
        return usuarioService.cadastroTelefone(token, telefoneDTO);
    }

}
