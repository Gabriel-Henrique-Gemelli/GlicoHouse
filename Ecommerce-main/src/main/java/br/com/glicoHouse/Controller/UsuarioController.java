package br.com.glicoHouse.Controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.glicoHouse.DTO.UserEMessage;
import br.com.glicoHouse.Entity.Usuario;
import br.com.glicoHouse.Enum.TipoPermissao;
import br.com.glicoHouse.Service.UsuarioService;
import br.com.glicoHouse.exception.Mensagem;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/api/usuario")
@RestController
@RequiredArgsConstructor
public class UsuarioController {
	private final UsuarioService usuarioService;

	@PostMapping("admin")
	@PreAuthorize("hasAuthority('ADMINISTRADOR')")
	public ResponseEntity<UserEMessage<Usuario>> criarAdmin(@RequestBody Usuario usuario, HttpServletRequest request) {
		try {
			usuario.setPermissao(TipoPermissao.ADMINISTRADOR);
			Usuario Salvar = usuarioService.salvar(usuario);
			return Mensagem.created(request, Salvar);
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}

	@PostMapping
	public ResponseEntity<UserEMessage<Usuario>> criarUsuario(@RequestBody Usuario usuario,
			HttpServletRequest request) {
		try {
			usuario.setPermissao(TipoPermissao.USUARIO);
			Usuario Salvar = usuarioService.salvar(usuario);
			return Mensagem.created(request, Salvar);
		} catch (DataIntegrityViolationException e) {
			return Mensagem.unprocessableEntity(request, null,
					"Usuario de email: " + usuario.getEmail() + " já existe");
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}

	@GetMapping
	@PreAuthorize("hasAuthority('ADMINISTRADOR')")
	public ResponseEntity<UserEMessage<Page<Usuario>>> GetAll(HttpServletRequest request, Pageable pageable) {
		try {
			Page<Usuario> usuarios = usuarioService.listarTodos(pageable);
			return Mensagem.ok(request, usuarios);

		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}


	@GetMapping("{id}")
	@PreAuthorize("hasAuthority('ADMINISTRADOR') OR ( hasAuthority('USUARIO') AND #id == authentication.principal.id)")
	public ResponseEntity<UserEMessage<Usuario>> findById(@PathVariable Long id, HttpServletRequest request) {
		try {
			Usuario usuario = usuarioService.findById(id);
			return Mensagem.ok(request, usuario);
		} catch (EntityNotFoundException e) {
			return Mensagem.notFound(request, null);
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}
}
