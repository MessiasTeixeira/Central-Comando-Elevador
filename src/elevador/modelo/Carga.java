package elevador.modelo;

import java.util.LinkedHashMap;
import java.util.Map;

public class Carga {

    private final Map<String, Integer> itens = new LinkedHashMap<>();

    public void entrar(String nome, int pesoKg) {
        itens.put(nome, pesoKg);
    }

    public void sair(String nome) {
        if (itens.remove(nome) == null) {
            throw new ElevadorException(nome + " não está no elevador.");
        }
    }

    public String tirarUltimo() {
        String ultimo = null;
        for (String nome : itens.keySet()) {
            ultimo = nome;
        }
        itens.remove(ultimo);
        return ultimo;
    }

    public int pesoTotalKg() {
        int total = 0;
        for (int peso : itens.values()) {
            total += peso;
        }
        return total;
    }
}
