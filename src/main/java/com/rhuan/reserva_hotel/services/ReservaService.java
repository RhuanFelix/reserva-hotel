package com.rhuan.reserva_hotel.services;

import com.rhuan.reserva_hotel.models.Reserva;
import com.rhuan.reserva_hotel.repositories.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {
    @Autowired
    private ReservaRepository reservaRepository;

    public Reserva adicionarReserva(Reserva reserva) {
        if (reserva.getDataReservaInicio().isBefore(LocalDate.now())) {
            System.out.println("Não é possível criar esta reserva pois, pois a data informada não é mais válida.");
            return null;
        }
        return reservaRepository.save(reserva);
    }

    public List<Reserva> listarTodasAsReservas() {
        return reservaRepository.findAll();
    }

    public Optional<Reserva> buscarReservaPorId(int id) {
        Optional<Reserva> hospede = reservaRepository.findById(id);
        String resultado = hospede.isEmpty() ? "Esta reserva não existe." : "Reserva encontrada.";
        System.out.println(resultado);
        return hospede;
    }

    public Reserva atualizarReserva(int id, Reserva atualizarReserva) {
        Reserva reserva = buscarReservaPorId(id).orElseThrow();
        reserva.setDataReservaInicio(atualizarReserva.getDataReservaInicio());
        reserva.setDataReservaFim(atualizarReserva.getDataReservaFim());
        reserva.setPreco(atualizarReserva.getPreco());
        reserva.setQuarto(atualizarReserva.getQuarto());
        System.out.println("Reserva atualizada.");
        return reservaRepository.save(reserva);
    }

    public void cancelarReserva(int id) {
        Reserva reserva = buscarReservaPorId(id).orElseThrow();
        System.out.println("Reserva cancelada");
        reservaRepository.delete(reserva);
    }
}
