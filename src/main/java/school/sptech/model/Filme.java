package school.sptech.model;

public class Filme extends Midia {
    private Integer duracaoMinutos;
    private String diretor;

    public Filme(String titulo, String genero, Integer anoLancamento, Double nota,
                 String sinopse, Integer duracaoMinutos, String diretor) {
        super(titulo, genero, anoLancamento, nota, sinopse);
        this.duracaoMinutos = duracaoMinutos;
        this.diretor = diretor;
    }

    public Filme(Integer id, String titulo, String genero, Integer anoLancamento,
                 Double nota, String sinopse, Integer duracaoMinutos, String diretor) {
        super(id, titulo, genero, anoLancamento, nota, sinopse);
        this.duracaoMinutos = duracaoMinutos;
        this.diretor = diretor;
    }

    @Override
    public String getTipo() {
        return "Filme";
    }

    // Ex.: 169 minutos -> "2h 49min"
    public String formatarDuracao() {
        return (duracaoMinutos / 60) + "h " + (duracaoMinutos % 60) + "min";
    }

    public Integer getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(Integer duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }

    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }
}
