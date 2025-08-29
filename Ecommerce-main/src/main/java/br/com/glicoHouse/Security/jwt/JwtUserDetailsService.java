package br.com.glicoHouse.Security.jwt;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.com.glicoHouse.Entity.Usuario;
import br.com.glicoHouse.Service.UsuarioService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class JwtUserDetailsService implements UserDetailsService {

	private final UsuarioService service;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		Usuario user = service.buscarPorEmail(email);
		if (user == null) {
			throw new UsernameNotFoundException("Usuário não encontrado com o email: " + email);
		}
		return new JwtUserDetail(user);

	}

	public JwtToken getTokenAuthenticated(String email) {
		Usuario Permissao = service.buscarPorEmail(email);
		return JwtUtils.createToken(Permissao.getId(), email,
				Permissao.getPermissao().name().substring("ROLE_".length()));
	}

}
