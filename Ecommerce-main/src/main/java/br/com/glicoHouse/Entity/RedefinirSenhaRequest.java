package br.com.glicoHouse.Entity;

import lombok.Data;

@Data
public class RedefinirSenhaRequest {

	public String token;
	public String novaSenha;
}
