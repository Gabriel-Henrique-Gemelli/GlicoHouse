package br.com.glicoHouse.Service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.glicoHouse.Entity.Carrinho;
import br.com.glicoHouse.Entity.ItemCarrinho;
import br.com.glicoHouse.Entity.Produto;
import br.com.glicoHouse.Entity.Usuario;
import br.com.glicoHouse.Repository.CarrinhoRepository;
import br.com.glicoHouse.Repository.ItemCarrinhoRepository;
import br.com.glicoHouse.Security.jwt.JwtUtils;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CarrinhoService {

	private final CarrinhoRepository repository;
	private final ProdutoService produtoService;
	private final UsuarioService usuarioService;
	private final ItemCarrinhoRepository itemCarrinhoService;

	@Transactional
	public void removerItemCarrinho(Long idItemCarrinho) {
		ItemCarrinho item = itemCarrinhoService.findById(idItemCarrinho)
				.orElseThrow(() -> new IllegalArgumentException("Item de carrinho nao encontrado"));
		Carrinho carrinho = item.getCarrinho();
		carrinho.getItens().remove(item);
		repository.save(carrinho);
	}

	@Transactional
	public Carrinho adicionarProduto(String token, Long idProduto, int quantidade) {
		Produto produto = produtoService.findById(idProduto);
		Usuario usuario = usuarioService.findById(JwtUtils.getUserIdFromToken(token));
		Carrinho carrinho = buscarOuCriarCarrinho(usuario);
		ItemCarrinho itemCarrinho = new ItemCarrinho();

		Optional<ItemCarrinho> itemExistente = carrinho.getItens().stream()
				.filter(item -> item.getProduto().getId().equals(produto.getId())).findFirst();

		if (produto.getQuantidade() < quantidade) {
			throw new IllegalArgumentException("Nao tem estoque suficiente");
		}

		if (itemExistente.isPresent()) {
			if (itemExistente.get().getQuantidade() + quantidade > produto.getQuantidade()) {
				throw new IllegalArgumentException("Valor ultrapassou a quantidade em estoque por:"
						+ (itemExistente.get().getQuantidade() + quantidade - produto.getQuantidade()));
			}
			ItemCarrinho item = itemExistente.get();
			item.setQuantidade(item.getQuantidade() + quantidade);
			return repository.save(carrinho);

		} else {
			itemCarrinho.setProduto(produto);
			itemCarrinho.setQuantidade(quantidade);
			itemCarrinho.setCarrinho(carrinho);
			itemCarrinho.setPrecoUnitario(produto.getPreco());
			itemCarrinho.setCustoUnitario(produto.getCusto());
			carrinho.getItens().add(itemCarrinho);
			carrinho.setUsuario(usuario);

			return repository.save(carrinho);
		}

	}

	@Transactional
	public Carrinho adicionarProdutoParaUsuario(Usuario usuario, Produto produto, int quantidade) {
		Carrinho carrinho = buscarOuCriarCarrinho(usuario);
		ItemCarrinho itemCarrinho = new ItemCarrinho();

		Optional<ItemCarrinho> itemExistente = carrinho.getItens().stream()
				.filter(item -> item.getProduto().getId().equals(produto.getId())).findFirst();

		if (!produto.isAtivo()) {
			throw new IllegalArgumentException("Produto inativo");
		}

		if (produto.getQuantidade() < quantidade) {
			throw new IllegalArgumentException("Estoque insuficiente");
		}

		if (itemExistente.isPresent()) {
			ItemCarrinho item = itemExistente.get();
			if (item.getQuantidade() + quantidade > produto.getQuantidade()) {
				throw new IllegalArgumentException("Quantidade ultrapassa o estoque");
			}
			item.setQuantidade(item.getQuantidade() + quantidade);
		} else {
			itemCarrinho.setProduto(produto);
			itemCarrinho.setQuantidade(quantidade);
			itemCarrinho.setCarrinho(carrinho);
			itemCarrinho.setPrecoUnitario(produto.getPreco());
			itemCarrinho.setCustoUnitario(produto.getCusto());
			carrinho.getItens().add(itemCarrinho);
		}
		return repository.save(carrinho);
	}

	@Transactional
	public Carrinho buscarOuCriarCarrinho(Usuario usuario) {
		Optional<Carrinho> carrinhoOpt = repository.findByUsuarioAndFinalizadoFalse(usuario);

		return carrinhoOpt.orElseGet(() -> {
			Carrinho novoCarrinho = new Carrinho();
			novoCarrinho.setUsuario(usuario);
			novoCarrinho.setFinalizado(false);
			return repository.save(novoCarrinho);
		});
	}
	

	public Carrinho Salvar(Carrinho carrinho) {
		return repository.save(carrinho);
	}

}
