package elevador;

import elevador.estrategia.EstrategiaAtendimento;
import elevador.estrategia.EstrategiaSSTF;
import elevador.iterator.ColecaoRequisicoes;
import elevador.iterator.ColecaoRequisicoesPadrao;
import elevador.iterator.IteratorRequisicoes;
import elevador.requisicao.Direcao;
import elevador.requisicao.Requisicao;
import elevador.requisicao.TipoRequisicao;

public class App {
    public static void main(String[] args) {
        ColecaoRequisicoes colecao = new ColecaoRequisicoesPadrao();

        colecao.adicionar(new Requisicao(1, TipoRequisicao.INTERNA, Direcao.NENHUMA));
        colecao.adicionar(new Requisicao(8, TipoRequisicao.INTERNA, Direcao.NENHUMA));
        colecao.adicionar(new Requisicao(3, TipoRequisicao.EXTERNA, Direcao.SUBIR));
        colecao.adicionar(new Requisicao(7, TipoRequisicao.EXTERNA, Direcao.DESCER));

        int andarAtual = 5;

        EstrategiaAtendimento estrategia = new EstrategiaSSTF();

        System.out.println("Elevador começa no andar: " +  andarAtual);


        while (!colecao.estaVazia()) {

            IteratorRequisicoes iterator = colecao.criarIterator();

            Requisicao proxima = estrategia.escolherProxima(iterator, andarAtual);

            System.out.println("Próxima requisição: andar " + proxima.getAndar());
            andarAtual = proxima.getAndar();

            System.out.println("Elevador chegou ao andar: " + andarAtual);
            colecao.remover(proxima);
        }

        System.out.println("Todas as requisições foram atendidas!");
    }
}

