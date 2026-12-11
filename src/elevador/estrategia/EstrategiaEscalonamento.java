package elevador.estrategia;

import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.Iterator;
import java.util.List;

public interface EstrategiaEscalonamento {

    String nome();

    Iterator<Requisicao> criarIterador(List<Requisicao> requisicoes, int andarAtual, Direcao sentido);

    static EstrategiaEscalonamento criar(String nome) {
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

    default int alvoDoDeslocamento(Requisicao proxima, int andarAtual, Direcao sentido, int ultimoAndar) {
        return proxima.andar();
    }
}
