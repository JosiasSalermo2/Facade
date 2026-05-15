public class Eliza extends Pessoa{

    private static Eliza instancia = new Eliza();

    private Eliza(){
        super("Eliza");
    }

    public static Eliza getInstancia(){
        return instancia;
    }

    @Override
    public String alimentar(){
        return "Eliza foi alimentada com café da manhã/almoço/lanche";
    }

    @Override
    public String higienizar(){
        return "Eliza foi higienizada (banho e escovação de dentes)";
    }

    public String brincar(){
        return "Eliza brincou e se divertiu";
    }

    public String estudar(){
        return "Eliza estudou letras e números";
    }
}
