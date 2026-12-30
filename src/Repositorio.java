import java.lang.reflect.Array;
import java.util.*;

class Repositorio{
    private List<List<Object>> repository = new ArrayList<>();
    FilmAction acoes = new FilmAction();
    private Scanner leitor = new Scanner(System.in);

    public void addRepository(){
        this.repository.add(acoes.addFilm());
    }
    public void listRepository(){
        for(int i = 0; i < this.repository.size(); i++){
            IO.println("ID: " + (i+1) + " - " + this.repository.get(i));
        }
    }
    public void removeRepository(){
        IO.println("Qual filme deseja apagar ? (Id)");
        IO.print("- ");
        String nomeFilme = leitor.nextLine();

        List<List<Object>> list = this.repository.stream()
                .filter(film -> film.getFirst().toString().equals(nomeFilme))
                .toList();

        this.repository.removeAll(list);
    }
    public List<List<Object>> returnList(){
        return this.repository;
    }
}