package br.com.aula.api.main;

import br.com.aula.api.model.EnderecoDTO;
import service.ViaCepService;

import java.io.IOException;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);
        ViaCepService viaCepService = new ViaCepService();

        System.out.println("=== Sistema de busca de CEP ===");
        System.out.println("Digite o CEP (apenas números, 8 digitos): ");

        String cep = scanner.nextLine();

        if (!cep.matches("\\d{8}")){
            System.err.println("Erro: CEP Inválido! Deve conter 8 digitos");
            scanner.close();
            return;
        }

        try {
            System.out.println("Buscando dados na API via CEP...");

            EnderecoDTO endereco = viaCepService.buscaEnderecoPorCep(cep);

            System.out.println("Dados encontrados:");
            System.out.println(endereco);

        } catch (IOException e) {
            System.err.println("Erro ao consultar a API ViaCEP.");
            System.err.println("Detalhes: " + e.getMessage());

        } catch (InterruptedException e) {
            System.err.println("A busca foi interrompida.");
            Thread.currentThread().interrupt();

        } finally {
            scanner.close();
        }
    }
}