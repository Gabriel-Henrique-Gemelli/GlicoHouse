package br.com.glicoHouse.Controller;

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
import br.com.glicoHouse.Entity.Produto;
import br.com.glicoHouse.Service.ProdutoService;
import br.com.glicoHouse.exception.Mensagem;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/api/produto")
@RestController
@RequiredArgsConstructor
public class ProdutoController {

	private final ProdutoService service;

	@PostMapping
	@PreAuthorize("hasAuthority('ADMINISTRADOR')")
	public ResponseEntity<UserEMessage<Produto>> criarProduto(@RequestBody Produto produto,
			HttpServletRequest request) {
		try {
			Produto Salvar = service.salvar(produto);
			return Mensagem.created(request, Salvar);
		} catch (IllegalArgumentException e) {
			return Mensagem.unprocessableEntity(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}

	@GetMapping
	public ResponseEntity<UserEMessage<Page<Produto>>> GetAll(HttpServletRequest request, Pageable pageable) {
		try {
			Page<Produto> produto = service.listarTodos(pageable);
			return Mensagem.ok(request, produto);

		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}

	@GetMapping("{id}")
	public ResponseEntity<UserEMessage<Produto>> findById(@PathVariable Long id, HttpServletRequest request) {
		try {
			Produto produto = service.findById(id);
			return Mensagem.ok(request, produto);
		} catch (EntityNotFoundException e) {
			return Mensagem.notFound(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}

	@GetMapping("/nome/{nome}")
	public ResponseEntity<UserEMessage<Produto>> findByNome(@PathVariable String nome, HttpServletRequest request) {
		try {
			Produto produto = service.buscarPorNome(nome);
			return Mensagem.ok(request, produto);
		} catch (EntityNotFoundException e) {
			return Mensagem.notFound(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}
}
