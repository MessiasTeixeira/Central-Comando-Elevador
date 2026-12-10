package elevador.estrategia;


import elevador.iterator.IteratorRequisicoes;
import elevador.requisicao.Requisicao;

public class EstrategiaSSTF implements EstrategiaAtendimento {
    @Override
    public Requisicao escolherProxima(IteratorRequisicoes iterator, int andarAtual) {
        if (!iterator.temProximo()){
            return null;
        }

        Requisicao maisProxima = iterator.proximo();
        int menorDistancia = Math.abs(maisProxima.getAndar() - andarAtual);

        while (iterator.temProximo()){
            Requisicao candidata = iterator.proximo();
            int distanciaCandidata = Math.abs(candidata.getAndar() - andarAtual);

            if (distanciaCandidata < menorDistancia){
                menorDistancia = distanciaCandidata;
                maisProxima = candidata;
            }
        }
        return  maisProxima;
    }
}
