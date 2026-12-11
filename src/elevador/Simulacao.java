package elevador;

import elevador.comando.BotaoAbrirPorta;
import elevador.comando.BotaoDaCabine;
import elevador.comando.BotaoDoPavimento;
import elevador.comando.BotaoFecharPorta;
import elevador.estado.Elevador;
import elevador.estrategia.EstrategiaEscalonamento;
import elevador.modelo.Direcao;
import elevador.modelo.ElevadorException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Simulacao {

    private final Elevador elevador;
    private final Scanner teclado;
    private int etapa = 0;

    public Simulacao(Elevador elevador, Scanner teclado) {
        this.elevador = elevador;
        this.teclado = teclado;
    }

    public void executar(Path arquivo) throws IOException {
        List<String> linhas = Files.readAllLines(arquivo, StandardCharsets.UTF_8);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            if (linha.isBlank()) {
                continue;
            }
            tentarExecutar(linha, "Erro: linha " + (i + 1) + " inválida.");
        }
        elevador.notificarAssinantes("");
        elevador.notificarAssinantes("=== FIM DO CENÁRIO ===");
    }

    public void executarInterativo() {
        elevador.notificarAssinantes("");
        elevador.notificarAssinantes("=== MODO INTERATIVO ===");
        elevador.notificarAssinantes("Digite comandos como no cenario.csv, por exemplo: CABINE;5  PAVIMENTO;3;SUBIR  ENTRA;Ana;70  ALGORITMO;SSTF  EXECUTAR  PAINEL");
        elevador.notificarAssinantes("Digite SAIR para terminar.");
        while (teclado.hasNextLine()) {
            String linha = teclado.nextLine().trim();
            if (linha.equalsIgnoreCase("SAIR")) {
                break;
            }
            if (!linha.isEmpty()) {
                tentarExecutar(linha, "Erro: comando inválido.");
            }
        }
        elevador.notificarAssinantes("");
        elevador.notificarAssinantes("=== FIM DA SIMULAÇÃO ===");
    }

    private void tentarExecutar(String linha, String mensagemDeErro) {
        try {
            executarLinha(linha.split(";"));
        } catch (ElevadorException e) {
            elevador.notificarAssinantes("Erro: " + e.getMessage());
        } catch (Exception e) {
            elevador.notificarAssinantes(mensagemDeErro);
        }
    }

    private void esperarEnter() {
        elevador.notificarAssinantes("");
        elevador.notificarAssinantes("(Enter para a próxima etapa)");
        if (teclado.hasNextLine()) {
            teclado.nextLine();
        }
    }

    private void executarLinha(String[] campos) {
        String comando = campos[0].toUpperCase();
        if (comando.equals("ETAPA")) {
            if (etapa > 0) {
                esperarEnter();
            }
            etapa++;
            elevador.notificarAssinantes("");
            elevador.notificarAssinantes("=== ETAPA " + etapa + ": " + campos[1] + " ===");
            if (campos.length > 2) {
                elevador.notificarAssinantes(campos[2]);
            }
            return;
        }

        elevador.notificarAssinantes("");
        elevador.notificarAssinantes("> " + String.join(" ", campos));
        switch (comando) {
            case "CABINE":
                new BotaoDaCabine(elevador, Integer.parseInt(campos[1])).executar();
                break;
            case "PAVIMENTO":
                new BotaoDoPavimento(elevador, Integer.parseInt(campos[1]), Direcao.valueOf(campos[2].toUpperCase())).executar();
                break;
            case "ABRIR_PORTA":
                new BotaoAbrirPorta(elevador).executar();
                break;
            case "FECHAR_PORTA":
                new BotaoFecharPorta(elevador).executar();
                break;
            case "ENTRA":
                elevador.entrar(campos[1], Integer.parseInt(campos[2]));
                break;
            case "SAI":
                elevador.sair(campos[1]);
                break;
            case "ALGORITMO":
                elevador.setEstrategia(EstrategiaEscalonamento.criar(campos[1].toUpperCase()));
                break;
            case "PASSO":
                int passos = Integer.parseInt(campos[1]);
                for (int i = 0; i < passos; i++) {
                    elevador.passo();
                }
                break;
            case "EXECUTAR":
                while (!elevador.estaOcioso()) {
                    elevador.passo();
                }
                break;
            case "PAINEL":
                elevador.mostrarPainel();
                break;
            default:
                throw new IllegalArgumentException();
        }
    }
}
