package school.sptech;

import school.sptech.dao.MidiaDAO;
import school.sptech.model.*;

public class Main {
    public static void main(String[] args) {
        MidiaDAO dao = new MidiaDAO();

        try {
            dao.cadastrar(new Filme("Interestelar", "Ficção Científica", 2014,
                    8.7, "Exploradores viajam por um buraco de minhoca.", 169, "Christopher Nolan"));
            dao.cadastrar(new Serie("Breaking Bad", "Drama", 2008,
                    9.5, "Um professor vira fabricante de drogas.", 5, 62, StatusSerie.FINALIZADA));

            System.out.println("--- Todas ---");
            for (Midia m : dao.listarTodas()) {
                System.out.println(m);
            }

            System.out.println("--- Busca por 'drama' ---");
            for (Midia m : dao.buscar("drama")) {
                System.out.println(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}