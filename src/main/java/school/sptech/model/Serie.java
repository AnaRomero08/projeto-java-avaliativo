package school.sptech.model;

public class Serie extends Midia {
    private Integer temporadas;
    private Integer episodios;
    private StatusSerie status;

    public Serie(String titulo, String genero, Integer anoLancamento, Double nota,
                 String sinopse, Integer temporadas, Integer episodios, StatusSerie status) {
        super(titulo, genero, anoLancamento, nota, sinopse);
        this.temporadas = temporadas;
        this.episodios = episodios;
        this.status = status;
    }

    public Serie(Integer id, String titulo, String genero, Integer anoLancamento,
                 Double nota, String sinopse, Integer temporadas, Integer episodios,
                 StatusSerie status) {
        super(id, titulo, genero, anoLancamento, nota, sinopse);
        this.temporadas = temporadas;
        this.episodios = episodios;
        this.status = status;
    }

    @Override
    public String getTipo() {
        return "Série";
    }

    public Double calcularMediaEpisodiosPorTemporada() {
        if (temporadas == 0) {
            return 0.0;
        }
        return episodios.doubleValue() / temporadas;
    }

    public Integer getTemporadas() { return temporadas; }
    public void setTemporadas(Integer temporadas) { this.temporadas = temporadas; }

    public Integer getEpisodios() { return episodios; }
    public void setEpisodios(Integer episodios) { this.episodios = episodios; }

    public StatusSerie getStatus() { return status; }
    public void setStatus(StatusSerie status) { this.status = status; }
}
