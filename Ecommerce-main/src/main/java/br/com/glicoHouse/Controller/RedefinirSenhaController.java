package br.com.glicoHouse.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.glicoHouse.DTO.EmailRequest;
import br.com.glicoHouse.DTO.UserEMessage;
import br.com.glicoHouse.Entity.RedefinirSenhaRequest;
import br.com.glicoHouse.Service.RedefinirSenhaService;
import br.com.glicoHouse.exception.Mensagem;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/senha")
@RequiredArgsConstructor
public class RedefinirSenhaController {

	private final RedefinirSenhaService service;

	@PostMapping("/solicitar")
	public ResponseEntity<UserEMessage<EmailRequest>> solicitar(@RequestBody EmailRequest request,
			HttpServletRequest httpRequest) {
		try {
			service.solicitarRedefinicaoSenha(request.getEmail());
			return Mensagem.ok(httpRequest, null, "Email de redefinição enviado.");
		} catch (IllegalArgumentException e) {
			return Mensagem.unprocessableEntity(httpRequest, null, e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			return Mensagem.badRequest(httpRequest, null, e.getMessage());
		}
	}

	@PostMapping("/redefinir")
	public ResponseEntity<UserEMessage<RedefinirSenhaRequest>> redefinir(@RequestBody RedefinirSenhaRequest request,
			HttpServletRequest httpRequest) {
		try {
			service.redefinirSenha(request.getToken(), request.getNovaSenha());
			return Mensagem.ok(httpRequest, null, "Senha redefinida com sucesso.");
		} catch (Exception e) {
			e.printStackTrace();
			return Mensagem.badRequest(httpRequest, null, e.getMessage());
		}
	}
}
