package br.com.glicoHouse.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class RedefinirSenha {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public long id;

	public String token;

	@OneToOne
	public Usuario usuario;

	private LocalDateTime expiracao;
}
