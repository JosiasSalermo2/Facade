public class Samuel extends Pessoa{

    private static Samuel instancia = new Samuel();

    private Samuel(){
        super("Samuel");
    }

    public static Samuel getInstancia(){
        return instancia;
    }

    @Override
    public String alimentar(){
        return "Samuel foi alimentado com leite materno";
    }

    @Override
    public String higienizar(){
        return "Samuel foi higienizado{troca de fralda e banho)";
    }

    public String fazer_dormir(){
        return "Samuel foi colocado para dormir";
    }
}
