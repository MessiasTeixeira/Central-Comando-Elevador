package elevador.estado;

import elevador.Elevador;

public class EstadoParado implements EstadoElevador {

    @Override
    public void subir(Elevador elevador) {
        System.out.println("Portas fechadas.");
        elevador.setEstado(new EstadoSubindo());
        System.out.println("Elevador começou a subir.");
    }

    @Override
    public void descer(Elevador elevador) {
        System.out.println("Portas fechadas.");
        elevador.setEstado(new EstadoDescendo());
        System.out.println("Elevador começou a descer.");
    }

    @Override
    public void parar(Elevador elevador) {
        System.out.println("O elevador já está parado.");
    }

    @Override
    public void abrir(Elevador elevador) {
        System.out.println("Portas abertas.");
    }

    @Override
    public void quebrar(Elevador elevador) {
        elevador.setEstado(new EstadoQuebrado());
        System.out.println("Elevador quebrou!");
    }

    @Override
    public void consertar(Elevador elevador) {
        System.out.println("O elevador não está quebrado.");
    }
}
