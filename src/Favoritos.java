import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Favoritos {
    private Scanner leitor = new Scanner(System.in);
    private List<List<Object>> listFavorites = new ArrayList<>();

    public void addFavorites(List<List<Object>> list){
        IO.println("Digite o nome do filme que deseja favoritar:");
        IO.print("- ");
        String nameFilm = leitor.nextLine();

        List<List<Object>> listFav = list.stream()
                .filter(film -> film.getFirst().toString().equals(nameFilm))
                .toList();

        this.listFavorites.addAll(listFav);
    }
    public void listFavorites(){
        for(int i = 0; i < this.listFavorites.size(); i++){
            IO.println(this.listFavorites.get(i));
        }
    }
    public void removerFavorites(){
        IO.println("Digite o nome do filme que deseja remover dos favoritos:");
        IO.print("- ");
        String nameFilm = leitor.nextLine();

        List<List<Object>> listFav = this.listFavorites.stream()
                .filter(film -> film.getFirst().toString().equals(nameFilm))
                .toList();

        this.listFavorites.removeAll(listFav);
    }
}
