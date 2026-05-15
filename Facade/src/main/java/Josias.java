public class Josias {

    private String nome = "Josias";

    public Josias(){

    }

    public String getNome(){
        return nome;
    }

    public String organizarDia(){
        return RotinaFacade.gerenciarRotinaDiaria();
    }

    public String organizarManha(){
        return RotinaFacade.gerenciarRotinaManha();
    }

    public String organizarTarde(){
        return RotinaFacade.gerenciarRotinaTarde();
    }

    public String organizarNoite(){
        return RotinaFacade.gerenciarRotinaNoite();
    }
}
