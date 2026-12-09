package elevador.iterator;

import java.util.ArrayList;
import java.util.List;


import elevador.requisicao.Requisicao;

public class ColecaoRequisicoesPadrao implements ColecaoRequisicoes {

    private final List<Requisicao> requisicoes = new ArrayList<>();

    @Override
    public void adicionar(Requisicao requisicao) {
        requisicoes.add(requisicao);
    }

    @Override
    public void remover(Requisicao requisicao) {
        requisicoes.remove(requisicao);
    }

    @Override
    public boolean estaVazia() {
        return requisicoes.isEmpty();
    }

    @Override
    public IteratorRequisicoes criarIterator() {
        return new IteratorRequisicoesPadrao(requisicoes);
    }
}
