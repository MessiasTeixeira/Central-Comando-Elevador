package elevador.proxy;

import elevador.modelo.ElevadorException;

public class SobrecargaException extends ElevadorException {

    public SobrecargaException(int pesoKg, int capacidadeKg) {
        super("Sobrecarga: " + pesoKg + " kg (máximo " + capacidadeKg + " kg).");
    }
}
