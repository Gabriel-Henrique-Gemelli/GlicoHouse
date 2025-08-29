package br.com.glicoHouse.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.glicoHouse.Entity.Compra;
import br.com.glicoHouse.Entity.Produto;

@Repository
public interface CompraRepository extends JpaRepository<Compra, Long> {
	@Query("""
			    SELECT COUNT(c),
			           SUM(c.valorTotal),
			           SUM(ic.quantidade * p.custo)
			    FROM Compra c
			    JOIN c.carrinho carr
			    JOIN carr.itens ic
			    JOIN ic.produto p
			    WHERE c.dataCompra >= :inicio AND c.dataCompra <= :fim
			""")
	Object[] buscarTotalVendasELucro(@Param("inicio") LocalDateTime inicio, @Param("fim") LocalDateTime fim);

	@Query("""
			    SELECT p
			    FROM Compra c
			    JOIN c.carrinho carr
			    JOIN carr.itens ic
			    JOIN ic.produto p
			    WHERE c.dataCompra BETWEEN :inicio AND :fim
			    GROUP BY p.id
			    ORDER BY SUM(ic.quantidade) DESC
			""")
	List<Produto> buscarProdutosMaisVendidos(@Param("inicio") LocalDateTime inicio, @Param("fim") LocalDateTime fim);

	@Query("""
			    SELECT p
			    FROM Produto p
			    WHERE p.vendido > 0
			    ORDER BY p.vendido DESC
			""")
	List<Produto> buscarProdutosMaisVendidos();

	@Query("""
			    SELECT p
			    FROM Produto p
			    WHERE p.quantidade <= :limite AND p.ativo = true
			    ORDER BY p.quantidade ASC
			""")
	List<Produto> buscarProdutosComBaixoEstoque(@Param("limite") int limite);

	@Query("""
			    SELECT c.usuario.id, c.usuario.nome, COUNT(c)
			    FROM Carrinho c
			    WHERE c.finalizado = true
			    GROUP BY c.usuario.id, c.usuario.nome
			    ORDER BY COUNT(c) DESC
			""")
	List<Object[]> buscarClientesQueMaisCompraram();
}
