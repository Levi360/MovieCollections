import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        int variable = -1;
        Scanner leitor = new Scanner(System.in);
        Repositorio repository = new Repositorio();
        Favoritos fav = new Favoritos();

        while(variable != 0){
            IO.println("------------------- MENU -------------------");
            IO.println("1 - Adicionar Filme");
            IO.println("2 - Remover Filme");
            IO.println("3 - Listar Filmes");
            IO.println("4 - Adicionar Favoritos");
            IO.println("5 - Remover Favoritos");
            IO.println("6 - Listar Favoritos");
            IO.println("7 - Editar Filme");
            IO.println("0 - Sair");
            IO.println("Digite sua opcao:");
            IO.print("- ");

            variable = Integer.parseInt(leitor.nextLine());

            switch(variable) {
                case 1 -> repository.addRepository();
                case 2 -> repository.removeRepository();
                case 3 -> repository.listRepository();
                case 4 -> {
                    List<List<Object>> listMain = repository.returnList();
                    fav.addFavorites(listMain);
                }
                case 5 -> fav.removerFavorites();
                case 6 -> fav.listFavorites();
                case 7 -> repository.editList();
                default -> IO.println("Opcao inválida");
            }
        }
    }
}