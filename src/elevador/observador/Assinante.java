package elevador.observador;

import elevador.modelo.Requisicao;
import java.util.List;

public interface Assinante {

    void atualizar(String mensagem);

    void atualizarPainel(List<Requisicao> requisicoes, String situacao, int andar, boolean portaAberta);
}
