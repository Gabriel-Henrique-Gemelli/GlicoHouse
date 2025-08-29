package br.com.glicoHouse.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class ItemCarrinho {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	private Carrinho carrinho;

	@ManyToOne
	private Produto produto;

	private int quantidade;

	private Double precoUnitario;

	private Double custoUnitario;
}
