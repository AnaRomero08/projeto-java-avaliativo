package school.sptech;

import school.sptech.model.Catalogo;
import school.sptech.view.TelaPrincipal;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            Catalogo catalogo = new Catalogo("Meu Catálogo");
            catalogo.carregarDoBanco();

            SwingUtilities.invokeLater(() -> new TelaPrincipal(catalogo).setVisible(true));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Não foi possível conectar ao banco: " + e.getMessage());
        }
    }
}