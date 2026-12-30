import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FilmAction {
    private String nameFilm;
    private int YearFilm;
    private Genero gen;
    private Scanner leitor = new Scanner(System.in);

    public List<Object> addFilm(){
        IO.println("Digite o nome do filme:");
        IO.print("- ");
        this.nameFilm = leitor.nextLine();

        IO.println("Digite o ano do filme:");
        IO.print("- ");
        this.YearFilm = Integer.parseInt(leitor.nextLine());

        this.gen = listGens();

        List<Object> film = new ArrayList<>(3);

        film.add(this.nameFilm);
        film.add(this.YearFilm);
        film.add(this.gen);

        return film;
    }
    private Genero listGens(){
        IO.println("Digite a opcao do genero do seu filme:");
        Genero[] generos = Genero.values();

        for(int i = 0; i < Genero.values().length; i++){
            IO.println((i+1) + " - " + generos[i]);
        }
        IO.print("- ");
        int valorGen = Integer.parseInt(leitor.nextLine());
        IO.println("Filme adicionado com sucesso!");

        return generos[valorGen-1];
    }

    @Override
    public String toString() {
        return "[Nome: " + this.nameFilm
                + " | Ano: " + this.YearFilm
                + " | Genero: " + this.gen
                + "]";
    }
}
