package br.com.alura.screenmatch.principal;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class PrincipalComBusca {
	
	// Apenas para teste, esses atributos ficariam escondidos em um properties ou env.
	private static String URL_BASIC = "https://www.googleapis.com/books/v1/volumes?q=";
	
	/*
	intitle: Retorna resultados em que o texto após essa palavra-chave é encontrado no título.
	inauthor: Retorna resultados em que o texto após essa palavra-chave é encontrado no autor.
	inpublisher: Retorna resultados em que o texto após essa palavra-chave é encontrado no editor.
	subject: Retorna resultados em que o texto após essa palavra-chave está listado na lista de categorias do volume.
	isbn: Retorna resultados em que o texto após essa palavra-chave é o número ISBN.
	lccn: Retorna resultados em que o texto após essa palavra-chave é o número de controle da Biblioteca do Congresso.
	oclc: Retorna resultados em que o texto após essa palavra-chave é o número da Online Computer Library Center.
	 */
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		Scanner leitura = new Scanner(System.in);
		
		System.out.println("Digite o nome do livro: ");
		String livro = "intitle:" + leitura.nextLine();
		
		System.out.println("Digite o nome do livro: ");
		String autor = "+inauthor:" + leitura.nextLine();

		String endereco = URL_BASIC + livro + autor;

		HttpClient client = HttpClient.newHttpClient();

		HttpRequest request = HttpRequest.newBuilder()
		        .uri(URI.create(endereco))
		        .GET()
		        .build();

		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

		System.out.println(response.body());
	}

}
