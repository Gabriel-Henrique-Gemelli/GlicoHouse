package br.com.glicoHouse.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.glicoHouse.DTO.ClientesQueMaisCompraramDTO;
import br.com.glicoHouse.DTO.ResumoVendasDTO;
import br.com.glicoHouse.Entity.Carrinho;
import br.com.glicoHouse.Entity.Compra;
import br.com.glicoHouse.Entity.ItemCarrinho;
import br.com.glicoHouse.Entity.Produto;
import br.com.glicoHouse.Entity.Usuario;
import br.com.glicoHouse.Repository.CompraRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompraService {

	private final CompraRepository repository;
	private final CarrinhoService carrinhoService;
	private final ProdutoService produtoService;
	private final UsuarioService usuarioService;

	@Transactional
	public void CriarCompraPadrao() {
		if (repository.count() < 2) {
			Usuario user1 = usuarioService.findById(1L);
			Usuario user2 = usuarioService.findById(2L);

			Produto prod1 = produtoService.findById(1L);
			Produto prod2 = produtoService.findById(2L);

			Carrinho carrinho1 = carrinhoService.buscarOuCriarCarrinho(user1);
			carrinhoService.adicionarProdutoParaUsuario(user1, prod2, 1);
			finalizarCarrinho(carrinho1);

			Carrinho carrinho2 = carrinhoService.buscarOuCriarCarrinho(user2);
			carrinhoService.adicionarProdutoParaUsuario(user2, prod2, 1);
			carrinhoService.adicionarProdutoParaUsuario(user2, prod1, 1);
			finalizarCarrinho(carrinho2);
		}
	}

	
	@Transactional
	public Compra finalizarCarrinho(Carrinho carrinho) {
		if (carrinho.isFinalizado()) {
			throw new IllegalArgumentException("Carrinho já finalizado");
		}
		if(carrinho.getItens().isEmpty()) {
			throw new IllegalArgumentException("Carrinho vazio, adicione produtos antes de finalizar");
		}
		Compra compra = new Compra();
		Double valorTotal = 0.0;
		LocalDateTime dataCompra = LocalDateTime.now();
		compra.setCarrinho(carrinho);
		compra.setUsuario(carrinho.getUsuario().getNome());

		for (ItemCarrinho item : carrinho.getItens()) {
			Double price = item.getProduto().getPreco();
			valorTotal += price * item.getQuantidade();
			Produto produto = item.getProduto();
			produtoService.AtualizarQuantidadeProduto(produto, item.getQuantidade());
		}

		compra.setValorTotal(valorTotal);
		compra.setDataCompra(dataCompra);

		repository.save(compra);

		carrinho.setFinalizado(true);

		carrinhoService.Salvar(carrinho);
		return compra;
	}

	public ResumoVendasDTO buscarTotalVendasELucro(LocalDateTime inicio, LocalDateTime fim) {
		Object[] compras = repository.buscarTotalVendasELucro(inicio, fim);
		ResumoVendasDTO resumoVendasDTO = new ResumoVendasDTO();
		List<Produto> maisVendidos = repository.buscarProdutosMaisVendidos(inicio, fim);

		if (compras != null) {

			int totalVendas = 0;
			double totalValorVendas = 0.0;
			double custo = 0.0;

			for (int i = 0; i < compras.length; i++) {
				Object[] compra = (Object[]) compras[i];

				totalVendas += compra[0] instanceof Long ? (Long) compra[0] : 0;
				totalValorVendas += compra[1] instanceof Double ? (Double) compra[1] : 0.0;
				custo += compra[2] instanceof Double ? (Double) compra[2] : 0.0;
				for (Produto produto : maisVendidos) {
					resumoVendasDTO.getProduto().add(produto);
				}
			}

			resumoVendasDTO.setTotalVendas(totalVendas);
			resumoVendasDTO.setTotalValorVendas(totalValorVendas);
			resumoVendasDTO.setTotalLucroVendas(totalValorVendas - custo);

			return resumoVendasDTO;

		}

		else {
			throw new IllegalArgumentException("Não foi encontrando vendas nesse período");
		}
	}

	public List<Produto> listarProdutosComBaixoEstoque(int limite) {
		return repository.buscarProdutosComBaixoEstoque(limite);
	}

	public List<Produto> listarProdutosMaisVendidos() {
		return repository.buscarProdutosMaisVendidos();
	}

	public List<ClientesQueMaisCompraramDTO> listarClientesQueMaisCompraram() {
		List<Object[]> clientes = repository.buscarClientesQueMaisCompraram();
		List<ClientesQueMaisCompraramDTO> clientesDTO = new ArrayList<>();
		for (Object[] cliente : clientes) {
			ClientesQueMaisCompraramDTO dto = new ClientesQueMaisCompraramDTO();
			dto.setId((Long) cliente[0]);
			dto.setNome((String) cliente[1]);
			dto.setTotalCompras((Long) cliente[2]);
			clientesDTO.add(dto);
		}
		return clientesDTO;

	}
}
