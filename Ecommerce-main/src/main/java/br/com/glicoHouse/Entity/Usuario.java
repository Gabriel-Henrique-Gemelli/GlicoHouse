package br.com.glicoHouse.Entity;

import br.com.glicoHouse.Enum.TipoPermissao;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
@Table(name = "usuario")
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;

	@NotBlank(message = "Nome não pode ser vazio")
	@Column(name = "NOME", length = 100)
	private String nome;

	@NotBlank(message = "Email não pode ser vazio")
	@Email(message = "Email inválido")
	@Column(name = "EMAIL", length = 100, unique = true)
	private String email;

	@NotBlank(message = "Senha não pode ser vazia")
	@Column(name = "SENHA", length = 200)
	private String senha;

	@Enumerated(EnumType.STRING)
	@Column(name = "PERMISSAO", length = 20)
	public TipoPermissao permissao;

}
