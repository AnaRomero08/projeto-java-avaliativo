package school.sptech.model;

public enum StatusSerie {
    EM_ANDAMENTO("Em andamento"),
    FINALIZADA("Finalizada"),
    CANCELADA("Cancelada");

    private String descricao;

    StatusSerie(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    // Converte o texto vindo do banco para o enum
    public static StatusSerie fromDescricao(String descricao) {
        for (StatusSerie s : values()) {
            if (s.descricao.equalsIgnoreCase(descricao)) {
                return s;
            }
        }
        throw new IllegalArgumentException("Status inválido: " + descricao);
    }

    @Override
    public String toString() {
        return descricao;
    }
}