package elevador.modelo;

import java.util.ArrayList;
import java.util.List;

public class Carga {

    private final List<String> nomes = new ArrayList<>();
    private final List<Integer> pesos = new ArrayList<>();

    public void entrar(String nome, int pesoKg) {
        nomes.add(nome);
        pesos.add(pesoKg);
    }

    public void sair(String nome) {
        int posicao = nomes.indexOf(nome);
        if (posicao == -1) {
            throw new ElevadorException(nome + " não está no elevador.");
        }
        nomes.remove(posicao);
        pesos.remove(posicao);
    }

    public String tirarUltimo() {
        int ultima = nomes.size() - 1;
        String nome = nomes.remove(ultima);
        pesos.remove(ultima);
        return nome;
    }

    public int pesoTotalKg() {
        int total = 0;
        for (int peso : pesos) {
            total += peso;
        }
        return total;
    }
}
