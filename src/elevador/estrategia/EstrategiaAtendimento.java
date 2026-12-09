package elevador.estrategia;

import elevador.iterator.IteratorRequisicoes;
import elevador.requisicao.Requisicao;

public interface EstrategiaAtendimento {
    Requisicao escolherProxima(
        IteratorRequisicoes iterator,
        int andarAtual
    );
}
