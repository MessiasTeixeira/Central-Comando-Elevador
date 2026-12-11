package elevador.iterador;

import elevador.modelo.Requisicao;
import java.util.Iterator;
import java.util.List;

public class IteradorFcfs implements Iterator<Requisicao> {

    private final List<Requisicao> requisicoes;
    private int posicao;

    public IteradorFcfs(List<Requisicao> requisicoes) {
        this.requisicoes = requisicoes;
    }

    @Override
    public boolean hasNext() {
        return posicao < requisicoes.size();
    }

    @Override
    public Requisicao next() {
        return requisicoes.get(posicao++);
    }
}
