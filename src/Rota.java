package src;

import java.util.ArrayList;
import java.util.List;

public class Rota {

    private final String codigo;
    private final ECidade cidadeOirgem;
    private final ECidade cidadeDestino;
    private final List<ECidade> cidadesIntermediarias = new ArrayList<>();

    public Rota(String codigo, ECidade origem, ECidade destino) {
        this.codigo = codigo;
        this.cidadeOirgem = origem;
        this.cidadeDestino = destino;
        if (!validar()) {
            throw new IllegalArgumentException("Rota inválida: " + codigo);
        }
    }

    /** Código de 4 dígitos; origem e destino devem ser cidades diferentes. */
    public boolean validar() {
        return codigo != null
                && codigo.matches("\\d{4}")
                && cidadeOirgem != null
                && cidadeDestino != null
                && cidadeOirgem != cidadeDestino;
    }

    public String getCodigo() {
        return codigo;
    }

    public ECidade getCidadeOirgem() {
        return cidadeOirgem;
    }

    public ECidade getCidadeDestino() {
        return cidadeDestino;
    }

    public List<ECidade> getCidadesIntermediarias() {
        return cidadesIntermediarias;
    }
}
