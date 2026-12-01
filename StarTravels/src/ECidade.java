package xavi;

public enum ECidade {
    BELO_HORIZONTE(10),
    FORTALEZA(20),
    RECIFE(30),
    JOAO_PESSOA(40),
    SAO_LUIS(50),
    NATAL(60);

    private final int codigo;

    ECidade(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}