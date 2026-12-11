package elevador.estrategia;

import elevador.iterador.Iterador;
import elevador.iterador.IteradorSstf;
import elevador.modelo.Direcao;
import elevador.modelo.Requisicao;
import java.util.List;

public class EstrategiaSstf extends EstrategiaEscalonamento {

    @Override
    public String nome() {
        return "SSTF";
    }

    @Override
    public Iterador criarIterador(List<Requisicao> requisicoes, int andarAtual, Direcao sentido) {
        return new IteradorSstf(requisicoes, andarAtual);
    }
}
