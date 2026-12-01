package school.sptech.model;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private String nome;
    private List<Midia> midias = new ArrayList<>();

    public Catalogo(String nome) {
        this.nome = nome;
    }

    public void adicionarMidia(Midia m) {
        midias.add(m);
    }

    public void removerMidia(Integer id) {
        midias.removeIf(m -> m.getId() != null && m.getId().equals(id));
    }

    public List<Midia> listarTodas() {
        return new ArrayList<>(midias);
    }

    public List<Midia> buscarPorTitulo(String titulo) {
        List<Midia> resultado = new ArrayList<>();
        for (Midia m : midias) {
            if (m.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    public List<Midia> buscarPorGenero(String genero) {
        List<Midia> resultado = new ArrayList<>();
        for (Midia m : midias) {
            if (m.getGenero().toLowerCase().contains(genero.toLowerCase())) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    public List<Filme> buscarFilmes() {
        List<Filme> filmes = new ArrayList<>();
        for (Midia m : midias) {
            if (m instanceof Filme) {
                filmes.add((Filme) m);
            }
        }
        return filmes;
    }

    public List<Serie> buscarSeries() {
        List<Serie> series = new ArrayList<>();
        for (Midia m : midias) {
            if (m instanceof Serie) {
                series.add((Serie) m);
            }
        }
        return series;
    }

    public List<Midia> listarBemAvaliadas() {
        List<Midia> resultado = new ArrayList<>();
        for (Midia m : midias) {
            if (m.isBemAvaliada()) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    public Double calcularNotaMedia() {
        if (midias.isEmpty()) {
            return 0.0;
        }
        double soma = 0;
        for (Midia m : midias) {
            soma += m.getNota();
        }
        return soma / midias.size();
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}
