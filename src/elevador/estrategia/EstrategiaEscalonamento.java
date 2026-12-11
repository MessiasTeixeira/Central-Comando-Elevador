package elevador.estrategia;

import elevador.iterador.Iterador;
import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.List;

public abstract class EstrategiaEscalonamento {

    public abstract String nome();

    public abstract Iterador criarIterador(List<Requisicao> requisicoes, int andarAtual, Direcao sentido);

    public static EstrategiaEscalonamento criar(String nome) {
        if (nome.equals("FCFS")) {
            return new EstrategiaFcfs();
        }
        if (nome.equals("SSTF")) {
            return new EstrategiaSstf();
        }
        if (nome.equals("SCAN")) {
            return new EstrategiaScan();
        }
        throw new IllegalArgumentException("Algoritmo desconhecido: " + nome);
    }

    public int alvoDoDeslocamento(Requisicao proxima, int andarAtual, Direcao sentido, int ultimoAndar) {
        return proxima.andar();
    }
}
