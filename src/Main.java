import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



void main() {
Scanner scanner = new Scanner(System.in);


    List<SessaoEstudo> sessoes = new ArrayList<>();
    sessoes.add(new SessaoEstudo("Java", "27/11/2026", 60, "primeira sessão do projeto"));
    sessoes.add(new SessaoEstudo("SQL", "28/12/2026", 60, "comandos basicos"));
    sessoes.add(new SessaoEstudo("Faculdade", "20/02/2027", 120, "Volta as aulas"));
    IO.println("Sessões cadastradas:");


    int opcao = -1;
    while(opcao != 0) {
        IO.println("Menu:");
        IO.println("1- Cadastrar sessão: ");
        IO.println("2- Listar sessões: ");
        IO.println("3- Filtar por tema");
        IO.println("4- Remover sessão ");
        IO.println("0- Sair ");
        opcao = scanner.nextInt();

     if (opcao ==1) {
         scanner.nextLine();
         IO.println("Tema: ");
         String tema = scanner.nextLine();
         IO.println("Data: ");
         String data = scanner.nextLine();
         IO.println("Minutos: ");
         int minutos = scanner.nextInt();
         scanner.nextLine();
         IO.println("Anotação: ");
         String anotacao = scanner.nextLine();
         sessoes.add(new SessaoEstudo(tema,data,minutos, anotacao));
         IO.println("Sessão cadastrada!");

     }else if (opcao ==2 ) {
         for (SessaoEstudo sessao : sessoes) {
             IO.println(sessao);
         }
     }else if  (opcao ==3) {
         scanner.nextLine();
         IO.println("Qual tema deve ser filtrado?");
         String temaBusca = scanner.nextLine();
         for (SessaoEstudo sessao : sessoes) {
             if (temaBusca.equalsIgnoreCase(sessao.getTema())) {
                 IO.println(sessao);
             }
         }

    }else if (opcao ==4) {
         for (int i = 0; i < sessoes.size(); i++) {
             IO.println(i + "-" + sessoes.get(i));
         }
         IO.println("Escolha a opção:");
         int indice = scanner.nextInt();
         if(indice >= 0 && indice < sessoes.size()) {
             IO.println("Sessão removida!");
         }else{
             IO.println("Número inválido");
         }


    }else if (opcao == 0){
      IO.println("Saindo..");

    }else { IO.println("Opção inválida");
}
}
    }

