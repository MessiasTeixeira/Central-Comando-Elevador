package elevador.comando;

import elevador.estado.Elevador;
import elevador.modelo.Direcao;

public class BotaoDoPavimento implements Comando {

    private final Elevador elevador;
    private final int andar;
    private final Direcao direcao;

    public BotaoDoPavimento(Elevador elevador, int andar, Direcao direcao) {
        this.elevador = elevador;
        this.andar = andar;
        this.direcao = direcao;
    }

    @Override
    public void executar() {
        elevador.apertarBotaoDoPavimento(andar, direcao);
    }
}
