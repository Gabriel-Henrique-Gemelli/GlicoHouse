package br.com.glicoHouse.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.glicoHouse.Entity.Carrinho;
import br.com.glicoHouse.Entity.Usuario;

@Repository
public interface CarrinhoRepository extends JpaRepository<Carrinho, Long> {

	Optional<Carrinho> findByUsuarioAndFinalizadoFalse(Usuario usuario);

}
