package br.com.glicoHouse.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
@Table(name = "compra")
public class Compra {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "usuario")
	private String usuario;

	@Column(name = "valor_total")
	@Positive(message = "O valor total deve ser positivo")
	private Double valorTotal;

	@OneToOne
	@JoinColumn(name = "carrinho_id")
	private Carrinho carrinho;

	@Column(name = "data_compra")
	private LocalDateTime dataCompra;

}
