package br.com.adocao.adocao_api.controller;

import br.com.adocao.adocao_api.dto.LoginDTO;
import br.com.adocao.adocao_api.dto.TokenDTO;
import br.com.adocao.adocao_api.model.Usuario;
import br.com.adocao.adocao_api.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthenticationController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody LoginDTO data){
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.email(), data.senha());
        var auth = this.authenticationManager.authenticate(usernamePassword);

        // Pega o usuário logado
        Usuario usuario = (Usuario) auth.getPrincipal();

        var token = tokenService.gerarToken(usuario);

        // Retorna o token E o nome do usuário
        return ResponseEntity.ok(new TokenDTO(token, usuario.getNome()));
    }
}