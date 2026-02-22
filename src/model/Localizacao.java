package model;

public class Localizacao {

    private String id;
    private double latitude;
    private double longitude;
    private String pais;
    private String estado;
    private String cidade;

    public Localizacao(String id, double latitude, double longitude, String pais, String estado, String cidade) {
        this.id = id;
        this.latitude = latitude;
        this.longitude = longitude;
        this.pais = pais;
        this.estado = estado;
        this.cidade = cidade;
    }
}