import java.util.*;

class Repositorio{
    private List<List<Object>> repository = new ArrayList<>();
    FilmAction acoes = new FilmAction();
    private Scanner leitor = new Scanner(System.in);
    private FilmAction filmAction = new FilmAction();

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
    public void editList(){
        IO.println("Digite o nome do filme que deseja editar:");
        IO.println("----------------- Catálogo ----------------");
        for(int i = 0; i < this.repository.size(); i++){
            IO.println((i+1) + " - " + this.repository.get(i));
        }
        IO.println("--------------------------------------------");
        IO.print("- ");
        String opt = leitor.nextLine();

        IO.println("Digite o que deseja alterar: ");
        IO.println("1 - Nome do filme");
        IO.println("2 - Ano do filme");
        IO.println("3 - Genero do filme");
        IO.print("- ");
        int optEdit = Integer.parseInt(leitor.nextLine());

        Object newNameFilm = null;
        Object newYearFilm = 0;
        Object newGen = null;

        if(optEdit == 1){
            IO.println("Digite o novo nome:");
            IO.print("- ");
            newNameFilm = leitor.nextLine();
        }else if(optEdit == 2){
            IO.println("Digite o novo ano:");
            IO.print("- ");
            newYearFilm = Integer.parseInt(leitor.nextLine());
        }else{
            IO.println("Digite o novo genero:");
            IO.print("- ");
            newGen = filmAction.listGens();
        }

        for(int i = 0; i < this.repository.size(); i++){
            if(this.repository.get(i).getFirst().equals(opt)){
                if(optEdit == 1){
                    this.repository.get(i).set((0), newNameFilm);
                }else if(optEdit == 2){
                    this.repository.get(i).set((1), newYearFilm);
                }else if(optEdit == 3){
                    this.repository.get(i).set((2), newGen);
                }

            }
        }
    }
}