public class RotinaFacade {

    public static String gerenciarRotinaManha(){
        StringBuilder rotina = new StringBuilder();

        rotina.append("=== ROTINA DA MANHÃ ===\n");
        rotina.append(Samuel.getInstancia().alimentar()).append("\n");
        rotina.append(Samuel.getInstancia().higienizar()).append("\n");
        rotina.append(Eliza.getInstancia().alimentar()).append("\n");
        rotina.append(Eliza.getInstancia().higienizar()).append("\n");
        rotina.append(Judy.getInstancia().alimentar()).append("\n");
        rotina.append(Judy.getInstancia().passear()).append("\n");

        return rotina.toString();
    }

    public static String gerenciarRotinaTarde(){
        StringBuilder rotina = new StringBuilder();

        rotina.append("=== ROTINA DA TARDE ===\n");
        rotina.append(Samuel.getInstancia().fazer_dormir()).append("\n");
        rotina.append(Eliza.getInstancia().brincar()).append("\n");
        rotina.append(Eliza.getInstancia().estudar()).append("\n");
        rotina.append(Judy.getInstancia().passear()).append("\n");

        return rotina.toString();
    }

    public static String gerenciarRotinaNoite(){
        StringBuilder rotina = new StringBuilder();

        rotina.append("=== ROTINA DA NOITE ===\n");
        rotina.append(Samuel.getInstancia().alimentar()).append("\n");
        rotina.append(Samuel.getInstancia().fazer_dormir()).append("\n");
        rotina.append(Eliza.getInstancia().alimentar()).append("\n");
        rotina.append(Eliza.getInstancia().higienizar()).append("\n");
        rotina.append(Eliza.getInstancia().estudar()).append("\n");
        rotina.append(Judy.getInstancia().alimentar()).append("\n");
        rotina.append(Judy.getInstancia().higienizar()).append("\n");

        return rotina.toString();
    }

    public static String gerenciarRotinaDiaria(){
        StringBuilder rotina = new StringBuilder();

        rotina.append(gerenciarRotinaManha()).append("\n");
        rotina.append(gerenciarRotinaTarde()).append("\n");
        rotina.append(gerenciarRotinaNoite()).append("\n");

        return rotina.toString();
    }
}
