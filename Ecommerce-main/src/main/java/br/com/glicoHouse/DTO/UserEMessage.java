package br.com.glicoHouse.DTO;

import br.com.glicoHouse.exception.ApiMessage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEMessage<T> {

	private T Data;
	private ApiMessage message;
}
