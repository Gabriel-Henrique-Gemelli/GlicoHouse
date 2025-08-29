package br.com.glicoHouse.Security.jwt;

import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;

import br.com.glicoHouse.Entity.Usuario;

public class JwtUserDetail extends User {
	private static final long serialVersionUID = 2070331301576908493L;
	private Usuario user;

	public JwtUserDetail(Usuario usuario) {
		super(usuario.getNome(), usuario.getSenha(), AuthorityUtils.createAuthorityList(usuario.getPermissao().name()));
		this.user = usuario;
	}

	public Long getId() {
		return this.user.getId();
	}

	public String getRole() {
		return this.user.getPermissao().name();
	}
}
