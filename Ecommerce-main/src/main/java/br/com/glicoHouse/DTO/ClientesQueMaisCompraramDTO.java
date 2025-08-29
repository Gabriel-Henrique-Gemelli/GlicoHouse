package br.com.glicoHouse.DTO;

import lombok.Data;

@Data
public class ClientesQueMaisCompraramDTO {

	private Long id;
	private String nome;
	private Long totalCompras;
}
