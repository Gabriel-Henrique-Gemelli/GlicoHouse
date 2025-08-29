package br.com.glicoHouse.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
@Table(name = "produto")
public class Produto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Nome não pode ser vazio")
	@Column(name = "NOME", length = 100, unique = true)
	private String nome;

	@NotBlank(message = "Descricao não pode ser vazio")
	@Column(name = "DESCRICAO", length = 100)
	private String descricao;

	@NotNull(message = "Preço não pode ser vazio")
	@Column(name = "PRECO", length = 100)
	@Positive(message = "Preço deve ser positivo")
	private Double preco;

	@NotNull(message = "Custo não pode ser vazio")
	@Column(name = "CUSTO")
	@Positive(message = "Custo deve ser positivo")
	private Double custo;

	@NotBlank(message = "Categoria não pode ser vazio")
	@Column(name = "CATEGORIA", length = 100)
	private String categoria;

	@NotNull(message = "Quantidade não pode ser vazio")
	@Column(name = "QUANTIDADE")
	@Min(value = 0, message = "Quantidade não pode ser negativa")
	private Integer quantidade;

	@Column(name = "quantidade_vendida")
	@Min(value = 0, message = "Quantidade vendida não pode ser negativa")
	private Integer vendido = 0;

	@Column(name = "ATIVO")
	private boolean ativo = true;

}
