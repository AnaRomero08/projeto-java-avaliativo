package school.sptech.model;

public abstract class Midia {
    private Integer id;
    private String titulo;
    private String genero;
    private Integer anoLancamento;
    private Double nota;
    private String sinopse;

    // Construtor para mídia nova (ainda sem id, que o banco gera)
    public Midia(String titulo, String genero, Integer anoLancamento,
                 Double nota, String sinopse) {
        this.titulo = titulo;
        this.genero = genero;
        this.anoLancamento = anoLancamento;
        this.nota = nota;
        this.sinopse = sinopse;
    }

    // Construtor para mídia que veio do banco (com id)
    public Midia(Integer id, String titulo, String genero, Integer anoLancamento,
                 Double nota, String sinopse) {
        this(titulo, genero, anoLancamento, nota, sinopse);
        this.id = id;
    }

    // Cada subclasse define o seu tipo (polimorfismo)
    public abstract String getTipo();

    public String exibirResumo() {
        return getTipo() + ": " + titulo + " (" + anoLancamento + ") - "
                + genero + " - Nota " + nota;
    }

    public Boolean isBemAvaliada() {
        return nota >= 7.5;
    }

    // Getters e setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Integer getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(Integer anoLancamento) { this.anoLancamento = anoLancamento; }

    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }

    public String getSinopse() { return sinopse; }
    public void setSinopse(String sinopse) { this.sinopse = sinopse; }

    @Override
    public String toString() {
        return exibirResumo();
    }
}