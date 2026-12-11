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

public class Simulacao {

    private final Elevador elevador;
    private int etapa = 0;

    public Simulacao(Elevador elevador) {
        this.elevador = elevador;
    }

    public void executar(Path arquivo) throws IOException {
        List<String> linhas = Files.readAllLines(arquivo, StandardCharsets.UTF_8);
        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            if (linha.isBlank()) {
                continue;
            }
            try {
                executarLinha(linha.split(";"));
            } catch (ElevadorException e) {
                elevador.notificarAssinantes("Erro: " + e.getMessage());
            } catch (Exception e) {
                elevador.notificarAssinantes("Erro: linha " + (i + 1) + " inválida.");
            }
        }
        elevador.notificarAssinantes("");
        elevador.notificarAssinantes("=== FIM DA SIMULAÇÃO ===");
    }

    private void executarLinha(String[] campos) {
        String comando = campos[0];
        if (comando.equals("ETAPA")) {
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
                new BotaoDoPavimento(elevador, Integer.parseInt(campos[1]), Direcao.valueOf(campos[2])).executar();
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
                elevador.setEstrategia(EstrategiaEscalonamento.criar(campos[1]));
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
