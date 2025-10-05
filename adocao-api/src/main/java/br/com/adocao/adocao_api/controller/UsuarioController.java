package br.com.adocao.adocao_api.controller;

import br.com.adocao.adocao_api.model.Usuario;
import br.com.adocao.adocao_api.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrarUsuario(@RequestBody Usuario usuario) {
        try {
            Usuario novoUsuario = usuarioService.cadastrar(usuario);
            novoUsuario.setSenha(null); // Nunca retorne a senha
            return ResponseEntity.status(HttpStatus.CREATED).body(novoUsuario);
            } catch (IllegalStateException e) {
                return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
