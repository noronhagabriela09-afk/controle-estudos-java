import java.util.ArrayList;
import java.util.List;

void main() {
    List<SessaoEstudo> sessoes = new ArrayList<>();
    sessoes.add(new SessaoEstudo("Java", "27/11/2026", 60, "primeira sessão do projeto"));
    sessoes.add(new SessaoEstudo("SQL", "28/12/2026", 60, "comandos basicos"));
    sessoes.add(new SessaoEstudo("Faculdade", "20/02/2027", 120, "Volta as aulas"));
    IO.println("Sessões cadastradas:");

    for (SessaoEstudo sessao : sessoes) {
        IO.println(sessao);
    }
    int total = 0;
    for (SessaoEstudo sessao : sessoes) {
        total += sessao.getMinutos();


    }
    IO.println("Total de minutos: " + total);

    IO.println("Sessões de SQL");
    for (SessaoEstudo sessao : sessoes) {
        if (sessao.getTema().equals("SQL")) {
            IO.println(sessao);

        }
    }
    IO.println("Removendo sessão faculdade...");
    sessoes.remove(2);
    IO.println("Sessões restantes: ");
    for (SessaoEstudo sessao : sessoes) {
        IO.println(sessao);
    }
}
