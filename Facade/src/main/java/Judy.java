public class Judy {

    private static Judy instancia = new Judy();

    private String nome = "Judy";

    private Judy(){

    }

    public static Judy getInstancia(){
        return instancia;
    }

    public String getNome(){
        return nome;
    }

    public String alimentar(){
        return "Judy foi alimentada com ração e água";
    }

    public String passear(){
        return "Judy foi levada para passear";
    }

    public String higienizar(){
        return "Judy foi higienizada (banho)";
    }
}
