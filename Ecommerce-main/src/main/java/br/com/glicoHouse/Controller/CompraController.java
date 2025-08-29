package br.com.glicoHouse.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.glicoHouse.DTO.BucarDataDTO;
import br.com.glicoHouse.DTO.ClientesQueMaisCompraramDTO;
import br.com.glicoHouse.DTO.ProdutoBaixoEstoqueDTO;
import br.com.glicoHouse.DTO.ProdutosMaisVendidosDTO;
import br.com.glicoHouse.DTO.ResumoVendasDTO;
import br.com.glicoHouse.DTO.UserEMessage;
import br.com.glicoHouse.Entity.Produto;
import br.com.glicoHouse.Service.CompraService;
import br.com.glicoHouse.exception.Mensagem;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RequestMapping("/api/relatorio")
@RestController
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ADMINISTRADOR')")
public class CompraController {

	private final CompraService compraService;

	@GetMapping("/totalvendaselucro")
	public ResponseEntity<UserEMessage<ResumoVendasDTO>> buscarTotalVendasELucro(@RequestBody BucarDataDTO DTO,
			HttpServletRequest request) {

		try {
			ResumoVendasDTO resumoVendasDTO = compraService.buscarTotalVendasELucro(DTO.getDataInicio(),
					DTO.getDataFim());
			return Mensagem.ok(request, resumoVendasDTO);
		} catch (IllegalArgumentException e) {
			return Mensagem.unprocessableEntity(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}

	}

	@GetMapping("/produtobaixoestoque/{quantidade}")
	public ResponseEntity<UserEMessage<List<ProdutoBaixoEstoqueDTO>>> produtoBaixoEstoque(
			@PathVariable int quantidade, HttpServletRequest request) {

		try {
			List<Produto> produto = compraService.listarProdutosComBaixoEstoque(quantidade);
			List<ProdutoBaixoEstoqueDTO> DTO = new ArrayList<ProdutoBaixoEstoqueDTO>();
			for (Produto p : produto) {
				ProdutoBaixoEstoqueDTO itens = new ProdutoBaixoEstoqueDTO();
				itens.setId(p.getId());
				itens.setNome(p.getNome());
				itens.setEstoque(p.getQuantidade());
				DTO.add(itens);
			}
			return Mensagem.ok(request, DTO);

		} catch (IllegalArgumentException e) {
			return Mensagem.unprocessableEntity(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}
	}

	@GetMapping("/produtosmaisvendidos")
	public ResponseEntity<UserEMessage<List<ProdutosMaisVendidosDTO>>> buscarProdutosMaisVendidos(
			HttpServletRequest request) {

		try {
			List<Produto> produto = compraService.listarProdutosMaisVendidos();
			List<ProdutosMaisVendidosDTO> DTO = new ArrayList<ProdutosMaisVendidosDTO>();
			for (Produto p : produto) {
				ProdutosMaisVendidosDTO itens = new ProdutosMaisVendidosDTO();
				itens.setId(p.getId());
				itens.setNome(p.getNome());
				itens.setQuantidadeVendida(p.getVendido());
				DTO.add(itens);
			}
			return Mensagem.ok(request, DTO);

		} catch (IllegalArgumentException e) {
			return Mensagem.unprocessableEntity(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}
	}

	@GetMapping("/clientesquemaiscompraram")
	public ResponseEntity<UserEMessage<List<ClientesQueMaisCompraramDTO>>> buscarClientesQueMaisCompraram(
			HttpServletRequest request) {

		try {
			List<ClientesQueMaisCompraramDTO> clientes = compraService.listarClientesQueMaisCompraram();
			return Mensagem.ok(request, clientes);

		} catch (IllegalArgumentException e) {
			return Mensagem.unprocessableEntity(request, null, e.getMessage());
		} catch (Exception e) {
			return Mensagem.badRequest(request, null, e.getMessage());
		}
	}

}
