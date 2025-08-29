package br.com.glicoHouse.DTO;

import lombok.Data;

@Data
public class ProdutosMaisVendidosDTO {

	private Long id;
	private String nome;
	private Integer quantidadeVendida;
}
