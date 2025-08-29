package br.com.glicoHouse.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.glicoHouse.DTO.AdicionarCarrinhoDTO;
import br.com.glicoHouse.DTO.UserEMessage;
import br.com.glicoHouse.Entity.Carrinho;
import br.com.glicoHouse.Entity.Compra;
import br.com.glicoHouse.Entity.Produto;
import br.com.glicoHouse.Entity.Usuario;
import br.com.glicoHouse.Security.jwt.JwtUtils;
import br.com.glicoHouse.Service.CarrinhoService;
import br.com.glicoHouse.Service.CompraService;
import br.com.glicoHouse.Service.ProdutoService;
import br.com.glicoHouse.Service.UsuarioService;
import br.com.glicoHouse.exception.Mensagem;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/api/carrinho")
@RestController
@RequiredArgsConstructor
public class CarrinhoController {

	private final CarrinhoService service;
	private final ProdutoService produtoService;
	private final UsuarioService usuarioService;
	private final CompraService compraService;

	@PostMapping
	public ResponseEntity<UserEMessage<Produto>> adicionarProduto(@RequestHeader("Authorization") String token,
			@RequestBody AdicionarCarrinhoDTO DTO, HttpServletRequest request) {

		try {
			Produto produto = produtoService.findById(DTO.getIdProduto());
			if (!produto.isAtivo()) {
				throw new IllegalArgumentException("Produto não está disponível para compra.");
			}

			service.adicionarProduto(token, DTO.getIdProduto(), DTO.getQuantidade());

			return Mensagem.created(request, produto, "Compra realizada com sucesso");
		} catch (IllegalArgumentException e) {
			return Mensagem.unprocessableEntity(request, null, e.getMessage());
		} catch (EntityNotFoundException e) {
			return Mensagem.notFound(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}

	@PostMapping("/finalizar")
	public ResponseEntity<UserEMessage<Compra>> finalizarCompra(@RequestHeader("Authorization") String token,
			HttpServletRequest request) {

		try {
			Usuario usuario = usuarioService.findById(JwtUtils.getUserIdFromToken(token));
			Carrinho carrinho = service.buscarOuCriarCarrinho(usuario);
			Compra compra = compraService.finalizarCarrinho(carrinho);
			return Mensagem.created(request, compra);
		} catch (IllegalArgumentException e) {
			return Mensagem.unprocessableEntity(request, null, e.getMessage());
		} catch (EntityNotFoundException e) {
			return Mensagem.notFound(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}

	@DeleteMapping("/remover/{produtoId}")
	public ResponseEntity<UserEMessage<Carrinho>> removerItemCarrinho(@RequestHeader("Authorization") String token,
			@PathVariable Long produtoId, HttpServletRequest request) {

		try {
			Usuario usuario = usuarioService.findById(JwtUtils.getUserIdFromToken(token));
			Carrinho carrinho = service.buscarOuCriarCarrinho(usuario);

			boolean removido = carrinho.getItens().removeIf(item -> item.getProduto().getId().equals(produtoId));

			if (!removido) {
				throw new IllegalArgumentException("Produto não está no carrinho");
			}

			Carrinho atualizado = service.Salvar(carrinho);
			return Mensagem.ok(request, atualizado);

		} catch (IllegalArgumentException e) {
			return Mensagem.unprocessableEntity(request, null, e.getMessage());
		} catch (EntityNotFoundException e) {
			return Mensagem.notFound(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}
	}
}
