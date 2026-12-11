package elevador.estrategia;

import elevador.iterador.IteradorScan;
import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.Iterator;
import java.util.List;

public class EstrategiaScan implements EstrategiaEscalonamento {

    @Override
    public String nome() {
        return "SCAN";
    }

    @Override
    public Iterator<Requisicao> criarIterador(List<Requisicao> requisicoes, int andarAtual, Direcao sentido) {
        return new IteradorScan(requisicoes, andarAtual, sentido);
    }

    @Override
    public int alvoDoDeslocamento(Requisicao proxima, int andarAtual, Direcao sentido, int ultimoAndar) {
        if (sentido == Direcao.SUBIR && proxima.andar() < andarAtual && andarAtual < ultimoAndar) {
            return ultimoAndar;
        }
        if (sentido == Direcao.DESCER && proxima.andar() > andarAtual && andarAtual > 0) {
            return 0;
        }
        return proxima.andar();
    }
}
