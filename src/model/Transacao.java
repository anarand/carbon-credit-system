package model;

import java.time.LocalDateTime;

public class Transacao {

    private String id;
    private LocalDateTime dataTransacao;
    private double valorTotal;
    private Lote lote;
    private Proprietario comprador;
    private Proprietario vendedor;

    public Transacao(String id, Lote lote, Proprietario comprador, Proprietario vendedor, double valorTotal) {
        this.id = id;
        this.lote = lote;
        this.comprador = comprador;
        this.vendedor = vendedor;
        this.valorTotal = valorTotal;
        this.dataTransacao = LocalDateTime.now();
    }
}