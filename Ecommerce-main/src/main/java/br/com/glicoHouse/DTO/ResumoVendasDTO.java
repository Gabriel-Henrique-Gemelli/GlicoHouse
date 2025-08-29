package br.com.glicoHouse.DTO;

import java.util.ArrayList;
import java.util.List;

import br.com.glicoHouse.Entity.Produto;
import lombok.Data;

@Data
public class ResumoVendasDTO {

	private long totalVendas;

	private Double totalValorVendas;

	private Double totalLucroVendas;

	private List<Produto> produto = new ArrayList<Produto>();
}
