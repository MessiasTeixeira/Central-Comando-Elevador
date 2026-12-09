package elevador;

import elevador.estado.EstadoElevador;
import elevador.estado.EstadoParado;

public class Elevador {

    private final int quantidadeAndares;
    private int andarAtual;
    private EstadoElevador estado;

    public Elevador(int quantidadeAndares) {
        if (quantidadeAndares < 0) {
            throw new IllegalArgumentException(
                "A quantidade de andares não pode ser negativa."
            );
        }

        this.quantidadeAndares = quantidadeAndares;
        this.andarAtual = 0;
        this.estado = new EstadoParado();
    }

    public void setEstado(EstadoElevador estado) {
        this.estado = estado;
    }

    public void subir() {
        estado.subir(this);
    }

    public void descer() {
        estado.descer(this);
    }

    public void parar() {
        estado.parar(this);
    }

    public void abrir() {
        estado.abrir(this);
    }

    public void quebrar() {
        estado.quebrar(this);
    }

    public void consertar() {
        estado.consertar(this);
    }

    public int getQuantidadeAndares() {
        return quantidadeAndares;
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public void setAndarAtual(int andarAtual) {
        if (andarAtual < 0 || andarAtual > quantidadeAndares) {
            throw new IllegalArgumentException("Andar inválido.");
        }

        this.andarAtual = andarAtual;
    }

    public EstadoElevador getEstado() {
        return estado;
    }
}
