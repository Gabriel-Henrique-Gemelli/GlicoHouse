package br.com.glicoHouse.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UsuarioLoginDTO {
	@NotBlank(message = "Campo email é obrigatório")
	private String email;

	@NotBlank(message = "Campo senha é obrigatório")
	private String senha;
}
