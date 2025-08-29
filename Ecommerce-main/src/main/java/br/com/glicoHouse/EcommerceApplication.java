package br.com.glicoHouse;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import br.com.glicoHouse.Service.CompraService;
import br.com.glicoHouse.Service.ProdutoService;
import br.com.glicoHouse.Service.UsuarioService;
import br.com.glicoHouse.Service.Utils;

@SpringBootApplication
public class EcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceApplication.class, args);
		Utils.formatarPreco();
		
	}
	
	@SuppressWarnings("unused")
	@Bean
	CommandLineRunner DadosPadrao(UsuarioService service,ProdutoService serviceProduto,CompraService compraService) {
		return args -> {
			service.criarAdminPadrao();
			service.criarUsuarioPadrao();
			serviceProduto.criarProdutosPadrao();
			compraService.CriarCompraPadrao();
			
			
			
		};
	}

}
