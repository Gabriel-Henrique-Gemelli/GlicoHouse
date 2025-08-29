package br.com.glicoHouse.DTO;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BucarDataDTO {

	private LocalDateTime dataInicio;
	private LocalDateTime dataFim;

}
