package br.com.glicoHouse.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.glicoHouse.Entity.RedefinirSenha;

@Repository
public interface RedefinirSenhaRepository extends JpaRepository<RedefinirSenha, Long> {

	Optional<RedefinirSenha> findByToken(String token);

}
