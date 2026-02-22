package model;

import java.time.LocalDate;

public class Proprietario {

    private String id;
    private String nome;
    private String tipo;
    private String cpfCnpj;
    private String email;
    private LocalDate dataCadastro;

    public Proprietario(String id, String nome, String tipo, String cpfCnpj, String email) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.cpfCnpj = cpfCnpj;
        this.email = email;
        this.dataCadastro = LocalDate.now();
    }

    public String getNome() {
        return nome;
    }
}