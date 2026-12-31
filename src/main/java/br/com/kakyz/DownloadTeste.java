package br.com.kakyz;

import java.nio.file.Path;
import br.com.kakyz.infrastructure.download.DownloadService;

public class DownloadTeste {
    public static void main(String[] args) {
        Path caminho = Path.of("data", "downloads", "teste.txt");
        DownloadService downloadService = new DownloadService();
        if (downloadService.baixar("https://raw.githubusercontent.com/github/gitignore/main/Java.gitignore",caminho)) {
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
        }
    }

}
