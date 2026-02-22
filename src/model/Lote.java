package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Lote {

    private String id;
    private int quantidadeCreditos;
    private String status;
    private LocalDate dataCriacao;
    private Localizacao localizacao;
    private List<Proprietario> proprietarios;

    public Lote(String id, Localizacao localizacao) {
        this.id = id;
        this.quantidadeCreditos = 1000;
        this.status = "Disponivel";
        this.dataCriacao = LocalDate.now();
        this.localizacao = localizacao;
        this.proprietarios = new ArrayList<>();
    }

    public void adicionarProprietario(Proprietario p) {
        if (proprietarios.size() < 3) {
            proprietarios.add(p);
        } else {
            System.out.println("Máximo de 3 proprietários atingido.");
        }
    }
}