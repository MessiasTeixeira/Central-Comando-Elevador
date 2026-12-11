package elevador.estrategia;

import elevador.iterador.Iterador;
import elevador.iterador.IteradorFcfs;
import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.List;

public class EstrategiaFcfs extends EstrategiaEscalonamento {

    @Override
    public String nome() {
        return "FCFS";
    }

    @Override
    public Iterador criarIterador(List<Requisicao> requisicoes, int andarAtual, Direcao sentido) {
        return new IteradorFcfs(requisicoes);
    }
}
