package br.com.adocao.adocao_api.controller;

import br.com.adocao.adocao_api.model.Usuario;
import br.com.adocao.adocao_api.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = usuarioService.listarTodos();

        // Dica de segurança: Em um cenário real, você poderia querer
        // limpar a senha antes de devolver a lista, para não expor o hash.
        usuarios.forEach(u -> u.setSenha(null));

        return ResponseEntity.ok(usuarios);
    }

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
