package br.com.glicoHouse.Service;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class Utils {
	
	   private static final HttpClient HTTP = HttpClient.newHttpClient();
	    private static final ObjectMapper MAPPER = new ObjectMapper();
	    private static final DateTimeFormatter PTAX_FMT = DateTimeFormatter.ofPattern("MM-dd-uuuu");

	    public record CotacaoDolar(BigDecimal compra, BigDecimal venda, String dataHora) {}

	    public static CotacaoDolar buscar(LocalDate data) {
	        try {
	            String dataParam = data.format(PTAX_FMT);
	            String url = "https://olinda.bcb.gov.br/olinda/servico/PTAX/versao/v1/odata/"
	                    + "CotacaoDolarDia(dataCotacao=@dataCotacao)?@dataCotacao='" + dataParam + "'&$top=100&$format=json";

	            HttpRequest req = HttpRequest.newBuilder(URI.create(url)).GET().build();
	            HttpResponse<String> resp = HTTP.send(req, HttpResponse.BodyHandlers.ofString());

	            JsonNode root = MAPPER.readTree(resp.body());
	            JsonNode arr = root.get("value");
	            if (arr == null || !arr.isArray() || arr.size() == 0) {
	                throw new IllegalStateException("Sem cotações para " + dataParam);
	            }
	            JsonNode last = arr.get(arr.size() - 1);
	            BigDecimal compra = new BigDecimal(last.get("cotacaoCompra").asText());
	            BigDecimal venda = new BigDecimal(last.get("cotacaoVenda").asText());
	            String dataHora = last.get("dataHoraCotacao").asText();
	            return new CotacaoDolar(compra, venda, dataHora);
	        } catch (Exception e) {
	            throw new RuntimeException("Falha ao consultar cotação PTAX", e);
	        }
	    }

	    public static void formatarPreco() {
	        CotacaoDolar c = buscar(LocalDate.of(2025, 8, 15));
	        System.out.println("Compra: " + c.compra() + " | Venda: " + c.venda() + " | " + c.dataHora());
	    }

}
