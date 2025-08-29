package br.com.glicoHouse.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.glicoHouse.Entity.Produto;
import br.com.glicoHouse.Repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {

	private final ProdutoRepository repository;

	@Transactional
	public void criarProdutosPadrao() {
		// ===== CATEGORIA: Insulinas =====
		if (repository.count() == 0) {
			
		Produto p1 = new Produto();
		p1.setNome("Insulina Glargina 100 UI/mL (Basal) - Frasco 10 mL");
		p1.setDescricao("Insulina de ação prolongada. Armazenar refrigerada (2–8°C).");
		p1.setCusto(60.00);
		p1.setPreco(89.90);
		p1.setCategoria("Insulinas");
		p1.setQuantidade(200);
		p1.setVendido(1200);

		Produto p2 = new Produto();
		p2.setNome("Insulina Lispro 100 UI/mL (Ação Rápida) - Refil 3 mL (cx c/5)");
		p2.setDescricao("Insulina de ação rápida para correção/bolus. Manter cadeia fria.");
		p2.setCusto(55.00);
		p2.setPreco(79.90);
		p2.setCategoria("Insulinas");
		p2.setQuantidade(180);
		p2.setVendido(980);

		Produto p3 = new Produto();
		p3.setNome("Insulina NPH 100 UI/mL (Intermediária) - Frasco 10 mL");
		p3.setDescricao("Insulina de ação intermediária. Agitar suavemente antes do uso.");
		p3.setCusto(35.00);
		p3.setPreco(54.90);
		p3.setCategoria("Insulinas");
		p3.setQuantidade(220);
		p3.setVendido(1450);

		// ===== CATEGORIA: Aplicação =====
		Produto p4 = new Produto();
		p4.setNome("Caneta Aplicadora Reutilizável para Refil 3 mL");
		p4.setDescricao("Compatível com refis padrão 3 mL. Ajuste de dose fácil.");
		p4.setCusto(25.00);
		p4.setPreco(49.90);
		p4.setCategoria("Aplicação");
		p4.setQuantidade(150);
		p4.setVendido(500);

		Produto p5 = new Produto();
		p5.setNome("Agulhas para Caneta 4 mm – Caixa c/ 100");
		p5.setDescricao("Agulhas descartáveis, embalagem estéril, rosca universal.");
		p5.setCusto(12.00);
		p5.setPreco(24.90);
		p5.setCategoria("Aplicação");
		p5.setQuantidade(300);
		p5.setVendido(800);

		Produto p6 = new Produto();
		p6.setNome("Seringas para Insulina 1 mL – Caixa c/ 100");
		p6.setDescricao("Seringas com agulha acoplada, graduação precisa.");
		p6.setCusto(15.00);
		p6.setPreco(29.90);
		p6.setCategoria("Aplicação");
		p6.setQuantidade(220);
		p6.setVendido(450);

		// ===== CATEGORIA: Monitoramento =====
		Produto p7 = new Produto();
		p7.setNome("Glicosímetro Digital");
		p7.setDescricao("Mede glicemia capilar; memória para leituras e média de 7/14/30 dias.");
		p7.setCusto(75.00);
		p7.setPreco(129.90);
		p7.setCategoria("Monitoramento");
		p7.setQuantidade(100);
		p7.setVendido(300);

		Produto p8 = new Produto();
		p8.setNome("Tiras de Teste para Glicemia – Caixa c/ 50");
		p8.setDescricao("Compatíveis com glicosímetro padrão; embalagem com dessecante.");
		p8.setCusto(40.00);
		p8.setPreco(69.90);
		p8.setCategoria("Monitoramento");
		p8.setQuantidade(400);
		p8.setVendido(2000);

		Produto p9 = new Produto();
		p9.setNome("Lancetas Estéreis – Caixa c/ 100");
		p9.setDescricao("Para punção capilar; compatíveis com maioria dos lancetadores.");
		p9.setCusto(10.00);
		p9.setPreco(19.90);
		p9.setCategoria("Monitoramento");
		p9.setQuantidade(350);
		p9.setVendido(1200);

		repository.saveAll(java.util.Arrays.asList(p1, p2, p3, p4, p5, p6, p7, p8, p9));
		}
	}

	@Transactional
	public Produto salvar(Produto produto) {
		if (!repository.findByNome(produto.getNome()).isEmpty()) {
			throw new IllegalArgumentException("Produto já existe");
		}

		return repository.save(produto);
	}

	@Transactional(readOnly = true)
	public Page<Produto> listarTodos(Pageable pageable) {
		Page<Produto> produto = repository.findAll(pageable);

		return produto;
	}

	@Transactional()
	public Produto AtualizarQuantidadeProduto(Produto produto, int quantidade) {
		produto.setQuantidade(produto.getQuantidade() - quantidade);
		produto.setVendido(produto.getVendido() + quantidade);
		return repository.save(produto);
	}

	@Transactional()
	public Produto AtualizarEstoque(Produto produto, int quantidade) {
		produto.setQuantidade(produto.getQuantidade() + quantidade);
		return repository.save(produto);
	}

	@Transactional(readOnly = true)
	public Produto buscarPorNome(String nome) {
		return repository.findByNome(nome).orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));
	}

	@Transactional(readOnly = true)
	public Produto findById(Long id) {
		return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
	}
}
