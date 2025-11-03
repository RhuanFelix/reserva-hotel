package com.rhuan.reserva_hotel.models;

import jakarta.persistence.*;

@Entity
@Table(name = "quartos")
public class Quarto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false, name = "tipo_quarto")
    private String tipoQuarto; // Comum, Suíte, Luxo
    @Column(nullable = false, name = "preco_por_noite")
    private double precoPorNoite;

    public Quarto() {}

    public Quarto(String tipoQuarto, double precoPorNoite) {
        this.tipoQuarto = tipoQuarto;
        this.precoPorNoite = precoPorNoite;
    }

    public int getId() {
        return id;
    }

    public String getTipoQuarto() {
        return tipoQuarto;
    }

    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto.toLowerCase();
    }

    public double getPrecoPorNoite() {
        return precoPorNoite;
    }

    public void setPrecoPorNoite(double precoPorNoite) {
        this.precoPorNoite = precoPorNoite;
    }
}
