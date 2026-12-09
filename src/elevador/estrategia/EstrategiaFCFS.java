package elevador.estrategia;

import elevador.iterator.IteratorRequisicoes;
import elevador.requisicao.Requisicao;

public class EstrategiaFCFS implements EstrategiaAtendimento {

    @Override
    public Requisicao escolherProxima(IteratorRequisicoes iterator, int andarAtual) {
        if (!iterator.temProximo()) {
            return null;
        }

        return iterator.proximo();
    }
}
