package br.com.adocao.adocao_api.config;

import br.com.adocao.adocao_api.repository.UsuarioRepository;
import br.com.adocao.adocao_api.service.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    TokenService tokenService;
    @Autowired
    UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // --- INÍCIO DO DIAGNÓSTICO ---
        System.out.println("--- INICIANDO SECURITY FILTER ---");
        System.out.println("URL da Requisição: " + request.getRequestURI());

        var token = this.recoverToken(request);

        if(token != null){
            System.out.println("Token encontrado: " + token);
            var email = tokenService.validarToken(token);
            System.out.println("Email extraído do token: " + email);

            if (!email.isEmpty()) {
                UserDetails user = usuarioRepository.findByEmail(email).orElse(null);

                if (user != null) {
                    System.out.println("Usuário encontrado no banco de dados: " + user.getUsername());
                    System.out.println("Permissões (Authorities) do usuário: " + user.getAuthorities());

                    var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    System.out.println("Usuário autenticado com sucesso no contexto de segurança.");
                } else {
                    System.out.println("!!! ERRO: Email do token é válido, mas o usuário não foi encontrado no banco de dados.");
                }
            } else {
                System.out.println("!!! AVISO: Token inválido ou expirado.");
            }
        } else {
            System.out.println("Nenhum token JWT encontrado no cabeçalho 'Authorization'.");
        }

        System.out.println("--- FINALIZANDO SECURITY FILTER ---");
        // --- FIM DO DIAGNÓSTICO ---

        filterChain.doFilter(request, response);
    }

    private String recoverToken(HttpServletRequest request){
        var authHeader = request.getHeader("Authorization");
        if(authHeader == null) return null;
        return authHeader.replace("Bearer ", "");
    }
}