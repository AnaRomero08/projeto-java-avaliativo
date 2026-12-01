package school.sptech.view;

import school.sptech.model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TelaPrincipal extends JFrame {

    private final Catalogo catalogo;

    // Campos comuns
    private JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Filme", "Série"});
    private JTextField txtTitulo = new JTextField();
    private JTextField txtGenero = new JTextField();
    private JTextField txtAno = new JTextField();
    private JTextField txtNota = new JTextField();
    private JTextField txtSinopse = new JTextField();

    // Campos exclusivos de Filme
    private JTextField txtDuracao = new JTextField();
    private JTextField txtDiretor = new JTextField();

    // Campos exclusivos de Série
    private JTextField txtTemporadas = new JTextField();
    private JTextField txtEpisodios = new JTextField();
    private JComboBox<StatusSerie> cmbStatus = new JComboBox<>(StatusSerie.values());

    // Painel que troca entre os campos de Filme e de Série
    private CardLayout cardLayout = new CardLayout();
    private JPanel painelExtras = new JPanel(cardLayout);

    // Busca e tabela
    private JTextField txtBusca = new JTextField(20);
    private DefaultTableModel modeloTabela;
    private JTable tabela;

    public TelaPrincipal(Catalogo catalogo) {
        this.catalogo = catalogo;

        setTitle("Catálogo de Filmes e Séries");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        montarTela();
        atualizarTabela(catalogo.listarTodas());
    }

    private void montarTela() {
        // ----- Formulário -----
        JPanel form = new JPanel(new GridLayout(0, 4, 8, 8));
        form.add(new JLabel("Tipo:"));
        form.add(cmbTipo);
        form.add(new JLabel("Título:"));
        form.add(txtTitulo);
        form.add(new JLabel("Gênero:"));
        form.add(txtGenero);
        form.add(new JLabel("Ano:"));
        form.add(txtAno);
        form.add(new JLabel("Nota (0 a 10):"));
        form.add(txtNota);
        form.add(new JLabel("Sinopse:"));
        form.add(txtSinopse);

        // ----- Campos extras (mudam conforme o tipo) -----
        JPanel extrasFilme = new JPanel(new GridLayout(1, 4, 8, 8));
        extrasFilme.add(new JLabel("Duração (min):"));
        extrasFilme.add(txtDuracao);
        extrasFilme.add(new JLabel("Diretor:"));
        extrasFilme.add(txtDiretor);

        JPanel extrasSerie = new JPanel(new GridLayout(1, 6, 8, 8));
        extrasSerie.add(new JLabel("Temporadas:"));
        extrasSerie.add(txtTemporadas);
        extrasSerie.add(new JLabel("Episódios:"));
        extrasSerie.add(txtEpisodios);
        extrasSerie.add(new JLabel("Status:"));
        extrasSerie.add(cmbStatus);

        painelExtras.add(extrasFilme, "Filme");
        painelExtras.add(extrasSerie, "Série");

        cmbTipo.addActionListener(e ->
                cardLayout.show(painelExtras, (String) cmbTipo.getSelectedItem()));

        // ----- Botão cadastrar -----
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.addActionListener(e -> cadastrar());
        JPanel painelCadastrar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelCadastrar.add(btnCadastrar);

        // ----- Busca -----
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscar());
        JButton btnTodos = new JButton("Mostrar todos");
        btnTodos.addActionListener(e -> {
            txtBusca.setText("");
            atualizarTabela(catalogo.listarTodas());
        });
        JButton btnExcluir = new JButton("Excluir selecionado");
        btnExcluir.addActionListener(e -> excluir());

        JPanel painelBusca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBusca.add(new JLabel("Buscar por título ou gênero:"));
        painelBusca.add(txtBusca);
        painelBusca.add(btnBuscar);
        painelBusca.add(btnTodos);
        painelBusca.add(btnExcluir);

        // ----- Parte de cima: tudo empilhado -----
        JPanel topo = new JPanel();
        topo.setLayout(new BoxLayout(topo, BoxLayout.Y_AXIS));
        topo.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topo.add(form);
        topo.add(Box.createVerticalStrut(8));
        topo.add(painelExtras);
        topo.add(painelCadastrar);
        topo.add(painelBusca);

        // ----- Tabela -----
        String[] colunas = {"ID", "Tipo", "Título", "Gênero", "Ano", "Nota", "Detalhes"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabela só para exibição
            }
        };
        tabela = new JTable(modeloTabela);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    private void cadastrar() {
        try {
            String titulo = txtTitulo.getText().trim();
            String genero = txtGenero.getText().trim();
            String sinopse = txtSinopse.getText().trim();

            if (titulo.isEmpty() || genero.isEmpty()) {
                throw new IllegalArgumentException("Título e gênero são obrigatórios.");
            }

            Integer ano = Integer.parseInt(txtAno.getText().trim());
            Double nota = Double.parseDouble(txtNota.getText().trim().replace(",", "."));
            if (nota < 0 || nota > 10) {
                throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
            }

            Midia midia;
            if (cmbTipo.getSelectedItem().equals("Filme")) {
                Integer duracao = Integer.parseInt(txtDuracao.getText().trim());
                String diretor = txtDiretor.getText().trim();
                midia = new Filme(titulo, genero, ano, nota, sinopse, duracao, diretor);
            } else {
                Integer temporadas = Integer.parseInt(txtTemporadas.getText().trim());
                Integer episodios = Integer.parseInt(txtEpisodios.getText().trim());
                StatusSerie status = (StatusSerie) cmbStatus.getSelectedItem();
                midia = new Serie(titulo, genero, ano, nota, sinopse, temporadas, episodios, status);
            }

            catalogo.adicionarMidia(midia);
            atualizarTabela(catalogo.listarTodas());
            limparCampos();
            JOptionPane.showMessageDialog(this, "Cadastrado com sucesso!");

        } catch (NumberFormatException ex) {
            erro("Preencha os campos numéricos (ano, nota, duração, temporadas, episódios) com números válidos.");
        } catch (IllegalArgumentException ex) {
            erro(ex.getMessage());
        } catch (SQLException ex) {
            erro("Erro no banco de dados: " + ex.getMessage());
        }
    }

    private void buscar() {
        String termo = txtBusca.getText().trim();
        if (termo.isEmpty()) {
            atualizarTabela(catalogo.listarTodas());
        } else {
            atualizarTabela(catalogo.buscar(termo));
        }
    }

    private void excluir() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            erro("Selecione uma linha da tabela para excluir.");
            return;
        }
        Integer id = (Integer) modeloTabela.getValueAt(linha, 0);
        int opcao = JOptionPane.showConfirmDialog(this,
                "Excluir a mídia selecionada?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            try {
                catalogo.removerMidia(id);
                atualizarTabela(catalogo.listarTodas());
            } catch (SQLException ex) {
                erro("Erro no banco de dados: " + ex.getMessage());
            }
        }
    }

    private void atualizarTabela(List<Midia> midias) {
        modeloTabela.setRowCount(0);
        for (Midia m : midias) {
            String detalhes;
            if (m instanceof Filme) {
                Filme f = (Filme) m;
                detalhes = f.formatarDuracao() + " - " + f.getDiretor();
            } else {
                Serie s = (Serie) m;
                detalhes = s.getTemporadas() + " temp., " + s.getEpisodios()
                        + " ep. - " + s.getStatus();
            }
            modeloTabela.addRow(new Object[]{
                    m.getId(), m.getTipo(), m.getTitulo(), m.getGenero(),
                    m.getAnoLancamento(), m.getNota(), detalhes
            });
        }
    }

    private void limparCampos() {
        txtTitulo.setText("");
        txtGenero.setText("");
        txtAno.setText("");
        txtNota.setText("");
        txtSinopse.setText("");
        txtDuracao.setText("");
        txtDiretor.setText("");
        txtTemporadas.setText("");
        txtEpisodios.setText("");
    }

    private void erro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }
}
