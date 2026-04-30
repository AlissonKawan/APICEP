package service;

import br.com.aula.api.model.EnderecoDTO;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ViaCepService {
    private static final String URL = "https://viacep.com.br/ws/";

    public EnderecoDTO buscaEnderecoPorCep(String cep) throws IOException, InterruptedException {
        String urlFinal = URL + cep + "/json";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlFinal))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response from server: " + response.body());

        if (response.statusCode() != 200) {
            throw new IOException("Erro ao buscar CEP. Status: " + response.statusCode());
        }

        if (response.body().contains("\"erro\"")) {
            throw new IOException("CEP não encontrado.");
        }

        Gson gson = new Gson();

        EnderecoDTO endereco = gson.fromJson(response.body(), EnderecoDTO.class);

        return endereco;
    }
}