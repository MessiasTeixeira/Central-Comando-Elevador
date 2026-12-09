package elevador.iterator;

import elevador.requisicao.Requisicao;

public interface ColecaoRequisicoes {

    void adicionar(Requisicao requisicao);

    void remover(Requisicao requisicao);

    boolean estaVazia();

    IteratorRequisicoes criarIterator();
}
