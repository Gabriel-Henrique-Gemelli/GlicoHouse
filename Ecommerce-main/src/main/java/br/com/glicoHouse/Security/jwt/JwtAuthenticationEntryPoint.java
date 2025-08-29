package br.com.glicoHouse.Security.jwt;

import java.io.IOException;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import br.com.glicoHouse.exception.Mensagem;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException, ServletException {
		try {
			log.info("Http status 401 {}", authException.getMessage());
			response.setHeader("www.authenticate", "Bearer realm='/api/auth'");
			response.sendError(401);
			Mensagem.unauthorized(request, response, "Acesso Negado");

		} catch (Exception e) {
			e.printStackTrace();
			Mensagem.unauthorized(request, null, "Acesso Negado");
		}

	}
}
