package school.sptech;

import school.sptech.model.*;

public class Main {
    public static void main(String[] args) {
        try {
            Catalogo catalogo = new Catalogo("Meu Catálogo");
            catalogo.carregarDoBanco();

            for (Midia m : catalogo.listarTodas()) {
                System.out.println(m);
            }
            System.out.println("Nota média: " + catalogo.calcularNotaMedia());
            System.out.println("Busca 'ficção': " + catalogo.buscar("ficção"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}