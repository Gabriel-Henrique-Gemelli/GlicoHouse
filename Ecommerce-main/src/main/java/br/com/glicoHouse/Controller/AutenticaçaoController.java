package br.com.glicoHouse.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.glicoHouse.DTO.UserEMessage;
import br.com.glicoHouse.DTO.UsuarioLoginDTO;
import br.com.glicoHouse.Security.jwt.JwtToken;
import br.com.glicoHouse.Security.jwt.JwtUserDetailsService;
import br.com.glicoHouse.exception.Mensagem;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AutenticaçaoController {
	private final JwtUserDetailsService jwtUserDetailsService;
	private final AuthenticationManager authmanager;

	@PostMapping()
	public ResponseEntity<UserEMessage<JwtToken>> autenticar(@RequestBody @Valid UsuarioLoginDTO DTO,
			HttpServletRequest request) {
		log.info("Processo de autenticaçao pelo login {}", DTO.getEmail());
		try {
			UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(DTO.getEmail(),
					DTO.getSenha());
			authmanager.authenticate(authToken);
			JwtToken token = jwtUserDetailsService.getTokenAuthenticated(DTO.getEmail());
			return Mensagem.ok(request, token);
		} catch (AuthenticationException e) {
			log.warn("Erro ao autenticar usuario {}: {}", DTO.getEmail(), e.getMessage());
			return Mensagem.unauthorized(request, null, e.getMessage());
		}

	}
}
