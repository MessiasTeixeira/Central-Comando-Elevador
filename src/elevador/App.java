package elevador;

import elevador.estado.Elevador;
import elevador.estrategia.EstrategiaEscalonamento;
import elevador.observador.Painel;
import elevador.proxy.Motor;
import elevador.proxy.MotorProxy;
import elevador.proxy.MotorReal;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Painel painel = new Painel(System.out);
        try {
            int andares = 0;
            int capacidadeKg = 0;
            String algoritmo = "";
            List<String> linhas = Files.readAllLines(Path.of("dados/configuracao.csv"), StandardCharsets.UTF_8);
            for (String linha : linhas) {
                String[] campos = linha.split(";");
                if (campos[0].equals("andares")) {
                    andares = Integer.parseInt(campos[1]);
                } else if (campos[0].equals("capacidade_kg")) {
                    capacidadeKg = Integer.parseInt(campos[1]);
                } else if (campos[0].equals("algoritmo")) {
                    algoritmo = campos[1];
                }
            }
            if (andares < 2 || capacidadeKg <= 0) {
                painel.atualizar("Erro: configuracao.csv inválido.");
                return;
            }

            Motor motor = new MotorProxy(new MotorReal(), capacidadeKg);
            Elevador elevador = new Elevador(andares, EstrategiaEscalonamento.criar(algoritmo), motor);
            elevador.inscrever(painel);

            Simulacao simulacao = new Simulacao(elevador, new Scanner(System.in));
            simulacao.executar(Path.of("dados/cenario.csv"));
            simulacao.executarInterativo();
        } catch (IOException e) {
            painel.atualizar("Erro: não foi possível ler os arquivos da pasta dados.");
        } catch (IllegalArgumentException e) {
            painel.atualizar("Erro: configuracao.csv inválido.");
        }
    }
}
