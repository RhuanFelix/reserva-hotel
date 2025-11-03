package com.rhuan.reserva_hotel.controllers;

import com.rhuan.reserva_hotel.models.Reserva;
import com.rhuan.reserva_hotel.services.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reserva")
public class ReservaController {
    @Autowired
    private ReservaService reservaService;

    @PostMapping
    public Reserva adicionarReserva(@RequestBody Reserva reserva) {
        return reservaService.adicionarReserva(reserva);
    }

    @GetMapping
    public List<Reserva> listarTodasAsReservas() {
        return reservaService.listarTodasAsReservas();
    }

    @GetMapping("/{id}")
    public Optional<Reserva> buscarReservaPorId(@PathVariable int id) {
        return reservaService.buscarReservaPorId(id);
    }

    @PutMapping("/{id}")
    public Reserva atualizarReserva(@PathVariable int id, @RequestBody Reserva reserva) {
        return reservaService.atualizarReserva(id, reserva);
    }

    @DeleteMapping("/{id}")
    public void cancelarReserva(@PathVariable int id) {
        reservaService.cancelarReserva(id);
    }
}
