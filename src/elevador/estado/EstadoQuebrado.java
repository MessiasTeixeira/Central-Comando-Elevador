package elevador.estado;

import elevador.Elevador;

public class EstadoQuebrado implements EstadoElevador {

    @Override
    public void subir(Elevador elevador) {
        System.out.println("Não é possível subir: elevador quebrado.");
    }

    @Override
    public void descer(Elevador elevador) {
        System.out.println("Não é possível descer: elevador quebrado.");
    }

    @Override
    public void parar(Elevador elevador) {
        System.out.println("O elevador está quebrado.");
    }

    @Override
    public void abrir(Elevador elevador) {
        System.out.println("Não é possível abrir as portas: elevador quebrado.");
    }

    @Override
    public void quebrar(Elevador elevador) {
        System.out.println("O elevador já está quebrado.");
    }

    @Override
    public void consertar(Elevador elevador) {
        elevador.setEstado(new EstadoParado());
        System.out.println("Elevador consertado.");
    }
}
