package elevador.observador;

import elevador.modelo.Requisicao;
import java.util.ArrayList;
import java.util.List;

public abstract class Publicadora {

    private final List<Assinante> assinantes = new ArrayList<>();

    public void inscrever(Assinante assinante) {
        assinantes.add(assinante);
    }

    public void desinscrever(Assinante assinante) {
        assinantes.remove(assinante);
    }

    public void notificarAssinantes(String mensagem) {
        for (Assinante assinante : assinantes) {
            assinante.atualizar(mensagem);
        }
    }

    protected void notificarPainel(List<Requisicao> requisicoes, String situacao, int andar, boolean portaAberta) {
        for (Assinante assinante : assinantes) {
            assinante.atualizarPainel(requisicoes, situacao, andar, portaAberta);
        }
    }
}
