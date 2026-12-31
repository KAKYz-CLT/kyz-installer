package br.com.kakyz.infrastructure.download;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class DownloadService {
    private final HttpClient httpClient = HttpClient.newBuilder()
    .followRedirects(HttpClient.Redirect.NORMAL)
    .connectTimeout(Duration.ofSeconds(10))
    .build();

    public boolean baixar(String url, Path arquivoDeDestino) {

        URI urlTransformada = URI.create(url);
        HttpRequest.Builder request = HttpRequest.newBuilder(urlTransformada);
        request.GET();
        HttpRequest requisicao = request.build();

        try {
            HttpResponse<byte[]> resposta = httpClient.send(
            requisicao,
            HttpResponse.BodyHandlers.ofByteArray()
            );
            System.out.println("Status: " + resposta.statusCode());
            System.out.println("URL final: " + resposta.uri());
            System.out.println("Status HTTP: " + resposta.statusCode());

            if (resposta.statusCode() >= 200 && resposta.statusCode() < 300) {
                if (arquivoDeDestino.getParent() == null ) {
                    System.out.println("Caminho sem diretório pai.");
                    return false;
                } 
                Files.createDirectories(arquivoDeDestino.getParent());
                Files.write(arquivoDeDestino, resposta.body());
                return true;
            }
        } catch (IOException erro) {
            erro.printStackTrace();
            return false;

        } catch (InterruptedException erro) {
            erro.printStackTrace();
            Thread.currentThread().interrupt();
            return false;
        }
        
        return false;
    }
}