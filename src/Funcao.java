public enum Funcao {
    OPERADOR("Operador"),
    COORDENADOR("Coordenador"),
    DIRETOR("Diretor"),
    CONTADOR("Contador"),
    GERENTE("Gerente"),
    ELETRICISTA("Eletricista"),
    RECEPCIONISTA("Recepcionista"),
    OUTRA("Outra");

    private final String descricao;

    Funcao(String descricao) {
        this.descricao = descricao;
    }
}
