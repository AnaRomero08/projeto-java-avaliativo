package school.sptech.dao;

import school.sptech.model.*;
import school.sptech.util.ConexaoBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MidiaDAO {

    // Consulta base: junta a tabela pai com as duas filhas
    private static final String SELECT_BASE =
            "SELECT m.id, m.titulo, m.genero, m.ano_lancamento, m.nota, m.sinopse, " +
                    "f.duracao_minutos, f.diretor, " +
                    "s.temporadas, s.episodios, s.status " +
                    "FROM midia m " +
                    "LEFT JOIN filme f ON f.id_midia = m.id " +
                    "LEFT JOIN serie s ON s.id_midia = m.id ";

    public void cadastrar(Midia midia) throws SQLException {
        String sqlMidia = "INSERT INTO midia (titulo, genero, ano_lancamento, nota, sinopse) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConexao()) {
            conn.setAutoCommit(false); // transação: ou salva tudo, ou nada
            try {
                int idGerado;

                // 1) Insere na tabela pai e recupera o id gerado
                try (PreparedStatement ps = conn.prepareStatement(sqlMidia, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, midia.getTitulo());
                    ps.setString(2, midia.getGenero());
                    ps.setInt(3, midia.getAnoLancamento());
                    ps.setDouble(4, midia.getNota());
                    ps.setString(5, midia.getSinopse());
                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        rs.next();
                        idGerado = rs.getInt(1);
                    }
                }

                // 2) Insere na tabela filha correspondente
                if (midia instanceof Filme) {
                    Filme f = (Filme) midia;
                    String sqlFilme = "INSERT INTO filme (id_midia, duracao_minutos, diretor) VALUES (?, ?, ?)";
                    try (PreparedStatement ps = conn.prepareStatement(sqlFilme)) {
                        ps.setInt(1, idGerado);
                        ps.setInt(2, f.getDuracaoMinutos());
                        ps.setString(3, f.getDiretor());
                        ps.executeUpdate();
                    }
                } else if (midia instanceof Serie) {
                    Serie s = (Serie) midia;
                    String sqlSerie = "INSERT INTO serie (id_midia, temporadas, episodios, status) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement ps = conn.prepareStatement(sqlSerie)) {
                        ps.setInt(1, idGerado);
                        ps.setInt(2, s.getTemporadas());
                        ps.setInt(3, s.getEpisodios());
                        ps.setString(4, s.getStatus().getDescricao());
                        ps.executeUpdate();
                    }
                }

                midia.setId(idGerado);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Midia> listarTodas() throws SQLException {
        return executarConsulta(SELECT_BASE + "ORDER BY m.titulo", null);
    }

    // Busca por título OU gênero
    public List<Midia> buscar(String termo) throws SQLException {
        String sql = SELECT_BASE + "WHERE m.titulo LIKE ? OR m.genero LIKE ? ORDER BY m.titulo";
        return executarConsulta(sql, "%" + termo + "%");
    }

    public void excluir(Integer id) throws SQLException {
        // As tabelas filhas são apagadas junto, por causa do ON DELETE CASCADE
        String sql = "DELETE FROM midia WHERE id = ?";
        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private List<Midia> executarConsulta(String sql, String termo) throws SQLException {
        List<Midia> lista = new ArrayList<>();

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (termo != null) {
                ps.setString(1, termo);
                ps.setString(2, termo);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarMidia(rs));
                }
            }
        }
        return lista;
    }

    // Decide se a linha é Filme ou Série olhando qual tabela filha veio preenchida
    private Midia montarMidia(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String titulo = rs.getString("titulo");
        String genero = rs.getString("genero");
        int ano = rs.getInt("ano_lancamento");
        double nota = rs.getDouble("nota");
        String sinopse = rs.getString("sinopse");

        String statusTexto = rs.getString("status");

        if (statusTexto != null) {
            return new Serie(id, titulo, genero, ano, nota, sinopse,
                    rs.getInt("temporadas"), rs.getInt("episodios"),
                    StatusSerie.fromDescricao(statusTexto));
        }
        return new Filme(id, titulo, genero, ano, nota, sinopse,
                rs.getInt("duracao_minutos"), rs.getString("diretor"));
    }
}
