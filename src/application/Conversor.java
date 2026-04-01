package application;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Locale;
import java.util.Scanner;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Conversor {

	public static void main(String[] args) throws Exception {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Type the value in reais : ");
		double valorReal = sc.nextDouble();

		System.out.println("Value : R$ " + valorReal);
		String url = "https://open.er-api.com/v6/latest/BRL";

		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();

		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

		JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
		JsonObject rates = json.getAsJsonObject("rates");

		double cotacaoUSD = rates.get("USD").getAsDouble();
		double cotacaoEUR = rates.get("EUR").getAsDouble();

		double valorUSD = valorReal * cotacaoUSD;
		double valorEUR = valorReal * cotacaoEUR;
		
		System.out.println("-----------------------------------------------------");
		System.out.printf("Valor do Dolar = %.2f%n", cotacaoUSD);
		System.out.printf("Valor do Euro = %.2f%n", cotacaoEUR);
		System.out.printf("R$ %.2f = USD %.2f%n", valorReal, valorUSD);
		System.out.printf("R$ %.2f = EUR %.2f%n", valorReal, valorEUR);
		LocalDateTime agora = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		System.out.println("DATA E HORA DA OPERAÇÃO : " + agora.format(formatter));
		System.out.println("----------------------------------------------------");
		sc.close();

	}

}
