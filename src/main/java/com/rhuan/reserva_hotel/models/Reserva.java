package com.rhuan.reserva_hotel.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "reservas")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false, name = "data_checkin")
    private LocalDate dataReservaInicio;
    @Column(nullable = false, name = "data_checkout")
    private LocalDate dataReservaFim;
    @Column(nullable = false, name = "preco")
    private double preco;
    @ManyToOne
    @JoinColumn(name = "id_hospede", nullable = false)
    private Hospede hospede;
    @ManyToOne
    @JoinColumn(name = "id_quarto", nullable = false)
    private Quarto quarto;

    public Reserva() {}

    public Reserva(LocalDate dataReservaInicio, LocalDate dataReservaFim, double preco, Hospede hospede, Quarto quarto) {
        this.dataReservaInicio = dataReservaInicio;
        this.dataReservaFim = dataReservaFim;
        this.preco = preco;
        this.hospede = hospede;
        this.quarto = quarto;
    }

    public int getId() {
        return id;
    }

    public LocalDate getDataReservaInicio() {
        return dataReservaInicio;
    }

    public void setDataReservaInicio(LocalDate dataReservaInicio) {
        this.dataReservaInicio = dataReservaInicio;
    }

    public LocalDate getDataReservaFim() {
        return dataReservaFim;
    }

    public void setDataReservaFim(LocalDate dataReservaFim) {
        this.dataReservaFim = dataReservaFim;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Hospede getHospede() {
        return hospede;
    }

    public void setHospede(Hospede hospede) {
        this.hospede = hospede;
    }

    public Quarto getQuarto() {
        return quarto;
    }

    public void setQuarto(Quarto quarto) {
        this.quarto = quarto;
    }
}
