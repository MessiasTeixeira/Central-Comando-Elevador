package elevador.proxy;

import elevador.modelo.Direcao;

public class MotorProxy implements Motor {

    private final Motor motorReal;
    private final int capacidadeKg;

    public MotorProxy(Motor motorReal, int capacidadeKg) {
        this.motorReal = motorReal;
        this.capacidadeKg = capacidadeKg;
    }

    @Override
    public void partir(Direcao sentido, int pesoKg) {
        if (pesoKg > capacidadeKg) {
            throw new SobrecargaException(pesoKg, capacidadeKg);
        }
        motorReal.partir(sentido, pesoKg);
    }

    @Override
    public int deslocarUmAndar(int andarAtual) {
        return motorReal.deslocarUmAndar(andarAtual);
    }
}
