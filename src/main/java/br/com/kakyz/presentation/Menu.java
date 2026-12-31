package br.com.kakyz.presentation;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import br.com.kakyz.domain.Aplicativo;
import br.com.kakyz.domain.enums.Origem;
import br.com.kakyz.service.AplicativoService;

public class Menu {

    private final AplicativoService aplicativoService;
    private final Scanner entrada;

    public Menu(AplicativoService aplicativoService, Scanner entrada) {

        this.aplicativoService = aplicativoService;
        this.entrada = entrada;
    }

    public void iniciar() {
        limpar();

        try {
            System.out.println("===========================");
            System.out.println("        KYZ - INSTALLER     ");
            System.out.println("===========================");
            System.out.println("");
            System.out.println("Aplicativo iniciado");
            System.out.println("");

            Thread.sleep(1000);

        } catch (InterruptedException erro) {
            System.out.println("A espera não pôde ser feita");
            aguardarEnter();
        }

        opcoes();
    }

    private void opcoes() {
        int opcao;

        do {
            limpar();

            System.out.println("============================");
            System.out.println("1 | Cadastrar Aplicativo");
            System.out.println("2 | Listar Aplicativos");
            System.out.println("3 | Remover Aplicativo");
            System.out.println("4 | Baixar Aplicativo");
            System.out.println("5 | Sair");
            System.out.println("============================");
            System.out.print("> ");

            if (entrada.hasNextInt()) {
                opcao = entrada.nextInt();
                entrada.nextLine();

                switch (opcao) {

                    case 1 -> {
                        try {
                            aplicativoService.adicionar(cadastrarAplicativo());
                            System.out.println("Aplicativo adicionado com sucesso!!");

                        } catch (IllegalStateException erro) {
                            System.out.println(erro.getMessage());

                        } catch (IllegalArgumentException erro) {
                            System.out.println(erro.getMessage());
                        }
                    }

                    case 2 -> {
                        listar();
                        aguardarEnter();
                    }

                    case 3 -> {
                        limpar();
                        removerAplicativo();
                    }

                    case 4 -> {
                        try {

                            limpar();
                            Optional<Aplicativo> selecionado = selecionarAplicativo();
                            limpar();
                            selecionado.ifPresent(aplicativo ->
                                System.out.printf("%s aplicativo selecionado com sucesso", aplicativo.getNome())
                            );
                            Thread.sleep(2000);
                        
                        } catch (InterruptedException erro) {
                            Thread.currentThread().interrupt();
                            System.out.println("A espera não pode ser feita");
                        }

                    }

                    case 5 -> {
                        try {
                            limpar();
                            System.out.println("Saindo...");
                            Thread.sleep(1000);

                        } catch (InterruptedException erro) {
                            Thread.currentThread().interrupt();
                            System.out.println("A espera não pôde ser feita");
                        }
                    }

                    default -> {
                        limpar();

                        try {
                            System.out.println("Opção inválida");
                            Thread.sleep(1000);

                        } catch (InterruptedException erro) {
                            Thread.currentThread().interrupt();
                            System.out.println("A espera não pôde ser feita");
                        }
                    }
                }

            } else {
                entrada.next();
                opcao = 0;
                System.out.println("Opção inválida");
                continue;
            }

        } while (opcao != 5);
    }

    private void listar() {
        limpar();

        List<Aplicativo> aplicativos = aplicativoService.listar();

        try {
            if (aplicativos.isEmpty()) {
                System.out.println("A lista está vazia");
                Thread.sleep(2000);

            } else {
                aplicativos.forEach(aplicativo ->
                    System.out.printf("%s | %s | %s | %s%n",
                        aplicativo.getNome(),
                        aplicativo.getOrigem(),
                        aplicativo.getUrl(),
                        aplicativo.getDominio()
                    )
                );

                Thread.sleep(2000);
            }

        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
            limpar();
            System.out.println("A espera não pôde ser feita");
        }
    }

    private Aplicativo cadastrarAplicativo() {

        limpar();
        System.out.println("Digite o nome do aplicativo: ");
        String nome = entrada.nextLine();

        limpar();
        System.out.println("Digite a URL do aplicativo: ");
        String url = entrada.nextLine();

        limpar();
        System.out.println("Digite o dominio da origem:");
        String dominio = entrada.nextLine();

        Origem origem = null;

        while (origem == null) {
            limpar();
            System.out.println("Digite a origem do aplicativo (SITE/GITHUB): ");

            String origemString = entrada.nextLine().toUpperCase();

            try {
                origem = Origem.valueOf(origemString);

            } catch (IllegalArgumentException erro) {
                limpar();
                System.out.println("A origem deve ser SITE ou GITHUB");
                aguardarEnter();
            }
        }

        return new Aplicativo(nome, url, origem, dominio);
    }

    private void removerAplicativo() {

        String dominio = "";

        while (!dominio.equals("0")) {
            List<Aplicativo> aplicativos = aplicativoService.listar();

            try {
                if (aplicativos.isEmpty()) {
                    System.out.println("A lista está vazia, não há o que remover");
                    Thread.sleep(1000);
                    dominio = "0";

                } else {
                    limpar();

                    aplicativos.forEach(aplicativo ->
                        System.out.printf(
                            "%s | %s | %s | %s%n",
                            aplicativo.getNome(),
                            aplicativo.getOrigem(),
                            aplicativo.getUrl(),
                            aplicativo.getDominio()
                        )
                    );

                    System.out.println("");
                    System.out.println("Digite o dominio do aplicativo que deseja remover (0 = sair)");

                    dominio = entrada.nextLine();

                    if (dominio.equals("0")) {
                        break;
                    }

                    if (aplicativoService.remover(dominio)) {
                        limpar();
                        System.out.printf("Aplicativo com dominio %s, removido com sucesso", dominio);
                        Thread.sleep(2000);

                    } else {
                        limpar();
                        System.out.printf("Aplicativo com dominio %s não encontrado", dominio);
                        Thread.sleep(2000);
                    }
                }

            } catch (InterruptedException erro) {
                Thread.currentThread().interrupt();
                limpar();
                System.out.println("A espera não pôde ser feita");
                aguardarEnter();
            }
        }
    }

    private Optional<Aplicativo> selecionarAplicativo() {
        List<Aplicativo> aplicativos = aplicativoService.listar();
        int i = 1;

        try {
            if (aplicativos.isEmpty()) {
                System.out.println("A lista esta vazia");
                Thread.sleep(2000);
                return Optional.empty();
                
            } else {
                for (Aplicativo aplicativo : aplicativos) {
                    System.out.printf("%d | %s%n", i, aplicativo.getNome());
                    i++;
                } 
            }

            System.out.printf("%nSelecione o aplicativo (número):");
            if (entrada.hasNextInt()) {
                
                int indice = entrada.nextInt();
                entrada.nextLine();

                if (indice > 0 && indice <= aplicativos.size()) {
                    return Optional.of(aplicativos.get(indice - 1));

                } else {
                    System.out.println("[ERROR] O indice esta fora do range da List");
                    return Optional.empty();
                }

                

            } else {
                entrada.nextLine();
                System.out.println("[ERROR] O indice deve ser um numero positivo");
                return Optional.empty();
            }

        } catch ( InterruptedException erro) {
            Thread.currentThread().interrupt();
            System.out.println("A espera não pode ser feita");
        }
        
        return Optional.empty();
            
    }

    private void aguardarEnter() {
        System.out.println();
        System.out.println("Pressione ENTER para continuar...");
        entrada.nextLine();
    }

    private void limpar() {
        try {
            new ProcessBuilder("cmd", "/c", "cls")
                .inheritIO()
                .start()
                .waitFor();

        } catch (IOException erro) {
            System.out.println("Não foi possível concluir a limpeza [ERROR] " + erro);

        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
            System.out.println("A limpeza foi interrompida de forma inesperada");
        }
    }
}