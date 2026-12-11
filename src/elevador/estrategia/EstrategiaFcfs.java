package elevador.estrategia;

import elevador.iterador.IteradorFcfs;
import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.Iterator;
import java.util.List;

public class EstrategiaFcfs implements EstrategiaEscalonamento {

    @Override
    public String nome() {
        return "FCFS";
    }

    @Override
    public Iterator<Requisicao> criarIterador(List<Requisicao> requisicoes, int andarAtual, Direcao sentido) {
        return new IteradorFcfs(requisicoes);
    }
}
