import model.*;

public class Main {

    public static void main(String[] args) {

        Localizacao loc = new Localizacao("1", -23.5, -46.6, "Brasil", "SP", "São Paulo");

        Proprietario p1 = new Proprietario("1", "Ana", "PF", "123456789", "ana@email.com");
        Proprietario p2 = new Proprietario("2", "Empresa Verde", "PJ", "987654321", "empresa@email.com");

        Lote lote = new Lote("L1", loc);

        lote.adicionarProprietario(p1);
        lote.adicionarProprietario(p2);

        Transacao t = new Transacao("T1", lote, p2, p1, 50000);

        System.out.println("Projeto executado com sucesso!");
    }
}