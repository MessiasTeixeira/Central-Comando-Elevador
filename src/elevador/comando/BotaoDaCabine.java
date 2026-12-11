package elevador.comando;

import elevador.estado.Elevador;

public class BotaoDaCabine implements Comando {

    private final Elevador elevador;
    private final int andar;

    public BotaoDaCabine(Elevador elevador, int andar) {
        this.elevador = elevador;
        this.andar = andar;
    }

    @Override
    public void executar() {
        elevador.apertarBotaoDaCabine(andar);
    }
}
