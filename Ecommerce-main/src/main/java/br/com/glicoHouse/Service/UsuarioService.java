package br.com.glicoHouse.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import br.com.glicoHouse.Entity.Usuario;
import br.com.glicoHouse.Enum.TipoPermissao;
import br.com.glicoHouse.Repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {
	private final UsuarioRepository usuarioRepository;
	private final PasswordEncoder Encoder;

	@Transactional
	public void criarAdminPadrao() {

		try {
			if (usuarioRepository.findByEmail("gabrielhenriquegemelli@gmail.com").isEmpty()) {
				Usuario admin = new Usuario();
				admin.setNome("Admin");
				admin.setSenha(Encoder.encode("123"));
				admin.setEmail("gabrielhenriquegemelli@gmail.com");
				admin.setPermissao(TipoPermissao.ADMINISTRADOR);

				usuarioRepository.save(admin);

			}
		} catch (Exception e) {
			e.getMessage();
		}

	}

	@Transactional(readOnly = true)
	public Usuario buscarPorEmail(String email) {
		return usuarioRepository.findByEmail(email)
				.orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
	}

	@Transactional
	public Usuario salvar(Usuario usuario) {

		usuario.setSenha(Encoder.encode(usuario.getSenha()));
		return usuarioRepository.save(usuario);
	}

	@Transactional(readOnly = true)
	public Page<Usuario> listarTodos(Pageable pageable) {
		Page<Usuario> user = usuarioRepository.findAll(pageable);

		return user;
	}

	
	@Transactional(readOnly = true)
	public Usuario buscarPorNome(String nome) {
		return usuarioRepository.findByNome(nome)
				.orElseThrow(() -> new ResponseStatusException(HttpStatusCode.valueOf(404), "Usuário não encontrado"));
	}

	@Transactional(readOnly = true)
	public Usuario findById(Long id) {
		return usuarioRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
	}

	@Transactional
	public void criarUsuarioPadrao() {

		try {
			if (usuarioRepository.count() > 1) {
				return;
			} else {
				Usuario user1 = new Usuario();
				user1.setNome("Joana");
				user1.setSenha(Encoder.encode("senha123"));
				user1.setEmail("joana@example.com");
				user1.setPermissao(TipoPermissao.USUARIO);

				Usuario user2 = new Usuario();
				user2.setNome("Carlos");
				user2.setSenha(Encoder.encode("carlos321"));
				user2.setEmail("carlos@example.com");
				user2.setPermissao(TipoPermissao.USUARIO);

				Usuario user3 = new Usuario();
				user3.setNome("Mariana");
				user3.setSenha(Encoder.encode("mari@456"));
				user3.setEmail("mariana@example.com");
				user3.setPermissao(TipoPermissao.USUARIO);

				usuarioRepository.saveAll(List.of(user1, user2, user3));
			}

		} catch (Exception e) {
			e.getMessage();
		}

	}
}
