package br.com.glicoHouse.Security.jwt;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JwtAuthorizationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUserDetailsService jwtUserDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		final String token = request.getHeader(JwtUtils.JWT_AUTHORIZATION);

		if (token == null || !token.startsWith(JwtUtils.JWT_BEARER)) {
			log.info("Token não encontrado ou inválido");
			filterChain.doFilter(request, response);
			return;
		}

		if (!JwtUtils.isTokenValid(token)) {
			log.warn("Token esta invalida ou expirado");
			filterChain.doFilter(request, response);
			return;
		}

		String nome = JwtUtils.getNomeFromToken(token);

		toAuthentication(request, nome);

		filterChain.doFilter(request, response);

	}

	private void toAuthentication(HttpServletRequest request, String nome) {
		UserDetails userDetails = jwtUserDetailsService.loadUserByUsername(nome);

		UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userDetails, null,
				userDetails.getAuthorities());

		auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
		SecurityContextHolder.getContext().setAuthentication(auth);
	}
}
