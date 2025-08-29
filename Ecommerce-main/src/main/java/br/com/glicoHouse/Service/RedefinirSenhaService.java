package br.com.glicoHouse.Service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.glicoHouse.Entity.RedefinirSenha;
import br.com.glicoHouse.Entity.Usuario;
import br.com.glicoHouse.Repository.RedefinirSenhaRepository;
import br.com.glicoHouse.Repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RedefinirSenhaService {

	private final RedefinirSenhaRepository repository;
	private final UsuarioRepository usuarioRepository;
	private final JavaMailSender mailSender;
	private final PasswordEncoder Encoder;

	public void redefinirSenha(String token, String novaSenha) {
		RedefinirSenha resetToken = repository.findByToken(token)
				.orElseThrow(() -> new IllegalArgumentException("Token inválido"));

		if (resetToken.getExpiracao().isBefore(LocalDateTime.now())) {
			throw new IllegalArgumentException("Token expirado");
		}

		Usuario usuario = resetToken.getUsuario();
		usuario.setSenha(Encoder.encode(novaSenha));
		usuarioRepository.save(usuario);

		repository.delete(resetToken);
	}

	public void solicitarRedefinicaoSenha(String email) {
		Usuario usuario = usuarioRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

		String token = UUID.randomUUID().toString();
		RedefinirSenha resetToken = new RedefinirSenha();
		resetToken.setToken(token);
		resetToken.setUsuario(usuario);
		resetToken.setExpiracao(LocalDateTime.now().plusHours(1));

		repository.save(resetToken);

		enviarEmail(email, token);
	}

	private void enviarEmail(String destino, String token) {
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(destino);
		mailMessage.setSubject("Redefinição de senha");
		mailMessage.setText("Token para alterar a senha: " + token);
		mailSender.send(mailMessage);
	}

}
