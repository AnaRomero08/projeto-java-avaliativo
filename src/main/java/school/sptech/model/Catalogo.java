package school.sptech.model;

import school.sptech.dao.MidiaDAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private String nome;
    private List<Midia> midias = new ArrayList<>();
    private MidiaDAO dao = new MidiaDAO();

    public Catalogo(String nome) {
        this.nome = nome;
    }

    // Carrega tudo do banco para a lista em memória
    public void carregarDoBanco() throws SQLException {
        midias = dao.listarTodas();
    }

    // Salva no banco e, se deu certo, adiciona na lista
    public void adicionarMidia(Midia m) throws SQLException {
        dao.cadastrar(m);
        midias.add(m);
    }

    public void removerMidia(Integer id) throws SQLException {
        dao.excluir(id);
        midias.removeIf(m -> m.getId() != null && m.getId().equals(id));
    }

    public List<Midia> listarTodas() {
        return new ArrayList<>(midias);
    }

    // Busca única por título OU gênero (usada pelo campo de busca da tela)
    public List<Midia> buscar(String termo) {
        List<Midia> resultado = new ArrayList<>();
        String t = termo.toLowerCase();
        for (Midia m : midias) {
            if (m.getTitulo().toLowerCase().contains(t)
                    || m.getGenero().toLowerCase().contains(t)) {
                resultado.add(m);
            }
        }
        return resultado;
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