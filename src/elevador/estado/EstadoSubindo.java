package elevador.estado;

import elevador.Elevador;

public class EstadoSubindo implements EstadoElevador {

    @Override
    public void subir(Elevador elevador) {
        System.out.println("O elevador já está subindo.");
    }

    @Override
    public void descer(Elevador elevador) {
        elevador.setEstado(new EstadoDescendo());
        System.out.println("Elevador mudou para descida.");
    }

    @Override
    public void parar(Elevador elevador) {
        elevador.setEstado(new EstadoParado());
        elevador.abrir();
    }

    @Override
    public void abrir(Elevador elevador) {
        System.out.println("Não é possível abrir as portas enquanto o elevador está subindo.");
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
