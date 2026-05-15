import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RotinaTest {

    @Test
    @DisplayName("Deve executar a rotina da manhã")
    void deveExecutarRotinaManha(){

        String resultadoEsperado =  "ROTINA DA MANHÃ";
        String rotina = RotinaFacade.gerenciarRotinaManha();

        assertNotNull(rotina, "A rotina da manhã não deve ser nula");
        assertTrue(rotina.contains(resultadoEsperado), "Deve conter o título 'ROTINA DA MANHÃ'");
        assertTrue(rotina.contains("Samuel foi alimentado"), "Samuel deve ser alimentado na manhã");
        assertTrue(rotina.contains("Samuel foi higienizado"), "Samuel deve ser higienizado na manhã");
        assertTrue(rotina.contains("Eliza foi alimentada"), "Eliza deve ser alimentada na manhã");
        assertTrue(rotina.contains("Eliza foi higienizada"), "Eliza deve ser higienizada na manhã");
        assertTrue(rotina.contains("Judy foi alimentada"), "Judy deve ser alimentada na manhã");
        assertTrue(rotina.contains("Judy foi levada para passear"), "Judy deve ser levada para passear na manhã");

    }


    @Test
    @DisplayName("Deve executar a rotina da tarde")
    void deveExecutarRotinaTarde(){
        String resultadoEsperado = "ROTINA DA TARDE";
        String rotina = RotinaFacade.gerenciarRotinaTarde();

        assertNotNull(rotina, "A rotina da tarde não deve ser nula");
        assertTrue(rotina.contains(resultadoEsperado), "Deve conter o título 'ROTINA DA TARDE'");
        assertTrue(rotina.contains("Samuel foi colocado para dormir"), "Samuel deve ser colocado para dormir na tarde");
        assertTrue(rotina.contains("Eliza brincou"), "Eliza deve brincar na tarde");
        assertTrue(rotina.contains("Eliza estudou"), "Eliza deve estudar na tarde");
        assertTrue(rotina.contains("Judy foi levada para passear"), "Judy deve ser levada para passear na tarde");
    }


    @Test
    @DisplayName("Deve executar a rotina da noite")
    void deveExecutarRotinaNoite(){
        String resultadoEsperado = "ROTINA DA NOITE";
        String rotina = RotinaFacade.gerenciarRotinaNoite();

        assertNotNull(rotina, "A rotina da noite não deve ser nula");
        assertTrue(rotina.contains(resultadoEsperado), "Deve conter o título 'ROTINA DA NOITE'");
        assertTrue(rotina.contains("Samuel foi alimentado"), "Samuel deve ser alimentado na noite");
        assertTrue(rotina.contains("Samuel foi colocado para dormir"), "Samuel deve ser colocado para dormir na noite");
        assertTrue(rotina.contains("Eliza foi alimentada"), "Eliza deve ser alimentada na noite");
        assertTrue(rotina.contains("Eliza foi higienizada"), "Eliza deve ser higienizada na noite");
        assertTrue(rotina.contains("Eliza estudou"), "Eliza deve estudar na noite");
        assertTrue(rotina.contains("Judy foi alimentada"), "Judy deve ser alimentada na noite");
        assertTrue(rotina.contains("Judy foi higienizada"), "Judy deve ser higienizada na noite");
    }


    @Test
    @DisplayName("Deve executar a rotina diária completa")
    void deveExecutarRotinaDiaria(){
        String resultadoEsperado = "ROTINA DA MANHÃ";
        String rotina = RotinaFacade.gerenciarRotinaDiaria();

        assertNotNull(rotina, "A rotina diária não deve ser nula");
        assertTrue(rotina.contains(resultadoEsperado), "Deve conter a rotina da manhã");
        assertTrue(rotina.contains("ROTINA DA TARDE"), "Deve conter a rotina da tarde");
        assertTrue(rotina.contains("ROTINA DA NOITE"), "Deve conter a rotina da noite");
    }


    @Test
    @DisplayName("Josias deve conseguir organizar o dia")
    void deveJosiasOrganizarDia(){
        Josias josias = new Josias();
        String resultadoEsperado = "ROTINA DA MANHÃ";
        String rotina = josias.organizarDia();

        assertNotNull(rotina, "Josias deve conseguir organizar o dia (resultado não nulo)");
        assertTrue(rotina.contains(resultadoEsperado), "Deve conter a rotina da manhã");
        assertTrue(rotina.contains("ROTINA DA TARDE"), "Deve conter a rotina da tarde");
        assertTrue(rotina.contains("ROTINA DA NOITE"), "Deve conter a rotina da noite");
    }


    @Test
    @DisplayName("Josias deve conseguir organizar apenas a manhã")
    void deveJosiasorganizarManha(){
        Josias josias = new Josias();
        String resultadoEsperado = "ROTINA DA MANHÃ";
        String rotina = josias.organizarManha();

        assertNotNull(rotina, "Josias deve conseguir organizar a manhã");
        assertTrue(rotina.contains(resultadoEsperado), "Deve conter o título da manhã");
        assertFalse(rotina.contains("ROTINA DA TARDE"), "A rotina da manhã não deve conter a tarde");
        assertFalse(rotina.contains("ROTINA DA NOITE"), "A rotina da manhã não deve conter a noite");
    }

    @Test
    @DisplayName("Josias deve conseguir organizar apenas a tarde")
    void deveJosiasOrganizarTarde(){
        Josias josias = new Josias();
        String resultadoEsperado = "ROTINA DA TARDE";
        String rotina = josias.organizarTarde();

        assertNotNull(rotina, "Josias deve conseguir organizar a tarde");
        assertTrue(rotina.contains(resultadoEsperado), "Deve conter o título da tarde");
        assertFalse(rotina.contains("ROTINA DA MANHÃ"), "A rotina da tarde não deve conter a manhã");
        assertFalse(rotina.contains("ROTINA DA NOITE"), "A rotina da tarde não deve conter a noite");



    }


    @Test
    @DisplayName("Josias deve conseguir organizar apenas a noite")
    void deveJosiasOrganizarNoite(){
        Josias josias = new Josias();
        String resultadoEsperado = "ROTINA DA NOITE";
        String rotina = josias.organizarNoite();

        assertNotNull(rotina, "Josias deve conseguir organizar a noite");
        assertTrue(rotina.contains(resultadoEsperado), "Deve conter o título da noite");
        assertFalse(rotina.contains("ROTINA DA MANHÃ"), "A rotina da noite não deve conter a manhã");
        assertFalse(rotina.contains("ROTINA DA TARDE"), "A rotina da noite não deve conter a tarde");
    }


    @Test
    @DisplayName("Samuel deve executar todas as suas operaçoes")
    void deveSamuelExecutarTodasAsOperacoes(){
        Samuel samuel = Samuel.getInstancia();
        String resultadoEsperado = "Samuel";

        String alimentacao = samuel.alimentar();
        String higiene = samuel.higienizar();
        String sono = samuel.fazer_dormir();

        assertNotNull(alimentacao, "Samuel deve retornar resultado da alimentação");
        assertTrue(alimentacao.contains(resultadoEsperado), "A alimentação deve mencionar Samuel");

        assertNotNull(higiene, "Samuel deve retornar resultado da higiene");
        assertTrue(higiene.contains(resultadoEsperado), "A higiene deve mencionar Samuel");

        assertNotNull(sono, "Samuel deve retornar resultado do sono");
        assertTrue(sono.contains(resultadoEsperado), "O sono deve mencionar Samuel");
    }


    @Test
    @DisplayName("Eliza deve executar todas as suas operações")
    void deveElizaExecutarTodasAsOperacoes(){
        Eliza eliza = Eliza.getInstancia();
        String resultadoEsperado = "Eliza";

        String alimentacao = eliza.alimentar();
        String higiene = eliza.higienizar();
        String brincadeira = eliza.brincar();
        String estudo = eliza.estudar();

        assertNotNull(alimentacao, "Eliza deve retornar resultado da alimentação");
        assertTrue(alimentacao.contains(resultadoEsperado), "A alimentação deve mencionar Eliza");

        assertNotNull(higiene, "Eliza deve retornar resultado da higiene");
        assertTrue(higiene.contains(resultadoEsperado), "A higiene deve mencionar Eliza");

        assertNotNull(brincadeira, "Eliza deve retornar resultado da brincadeira");
        assertTrue(brincadeira.contains(resultadoEsperado), "A brincadeira deve mencionar Eliza");

        assertNotNull(estudo, "Eliza deve retornar resultado do estudo");
        assertTrue(estudo.contains(resultadoEsperado), "O estudo deve mencionar Eliza");

    }

    @Test
    @DisplayName("Judy deve executar todas as suas operações")
    void deveJudyExecutarTodasAsOperacoes(){
        Judy judy = Judy.getInstancia();
        String resultadoEsperado = "Judy";

        String alimentacao = judy.alimentar();
        String passeio = judy.passear();
        String higiene = judy.higienizar();

        assertNotNull(alimentacao, "Judy deve retornar resultado da alimentação");
        assertTrue(alimentacao.contains(resultadoEsperado), "A alimentação deve mencionar Judy");

        assertNotNull(passeio, "Judy deve retornar resultado do passeio");
        assertTrue(passeio.contains(resultadoEsperado), "O passeio deve mencionar Judy");

        assertNotNull(higiene, "Judy deve retornar resultado da higiene");
        assertTrue(higiene.contains(resultadoEsperado), "A higiene deve mencionar Judy");

    }


}
