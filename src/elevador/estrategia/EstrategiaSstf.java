package elevador.estrategia;

import elevador.iterador.IteradorSstf;
import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.Iterator;
import java.util.List;

public class EstrategiaSstf implements EstrategiaEscalonamento {

    @Override
    public String nome() {
        return "SSTF";
    }

    @Override
    public Iterator<Requisicao> criarIterador(List<Requisicao> requisicoes, int andarAtual, Direcao sentido) {
        return new IteradorSstf(requisicoes, andarAtual);
    }
}
