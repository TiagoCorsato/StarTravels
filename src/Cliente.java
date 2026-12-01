package src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cliente {

    private final String nome;
    private final String sobrenome;
    private final String numeroRegistro;
    private final List<Bilhete> bilhetes = new ArrayList<>();
    private static int nextRegistro = 1;

    public Cliente(String nome, String sobrenome) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.numeroRegistro = String.valueOf(nextRegistro);
        nextRegistro++;
    }

    /** Monta um bilhete com a sequência de voos e o atribui ao cliente. */
    public void comprarBilhete(Bilhete bilhete) {
        if (bilhete == null) {
            throw new IllegalArgumentException("Bilhete nulo");
        }
        if (bilhete.getVoos().isEmpty()) {
            throw new IllegalArgumentException("Bilhete sem voos");
        }
        bilhetes.add(bilhete);
        return;
    }

    public double calcularTotalGasto() {
        double total = 0;
        for (Bilhete b : bilhetes) {
            total += b.calcularPrecoVenda(App.COMISSAO);
        }
        return total;
    }

    public List<Bilhete> getHistoricoBilhetes() {
        return Collections.unmodifiableList(bilhetes);
    }

    public String getNome() {
        return nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public String getNumeroRegistro() {
        return numeroRegistro;
    }

}
