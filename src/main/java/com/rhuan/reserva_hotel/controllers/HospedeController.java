package com.rhuan.reserva_hotel.controllers;

import com.rhuan.reserva_hotel.models.Hospede;
import com.rhuan.reserva_hotel.services.HospedeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/hospede")
public class HospedeController {
    @Autowired
    private HospedeService hospedeService;

    @PostMapping
    public Hospede cadastrarHospede(@RequestBody Hospede hospede) {
        return hospedeService.cadastrarHospede(hospede);
    }

    @GetMapping
    public List<Hospede> listarTodosOsHospedes() {
        return hospedeService.listarTodosOsHospedes();
    }

    @GetMapping("/{id}")
    public Optional<Hospede> buscarHospedePorId(@PathVariable int id) {
        return hospedeService.buscarHospedePorId(id);
    }

    @PutMapping("/{id}")
    public Hospede atualizarHospede(@PathVariable int id, @RequestBody Hospede hospede) {
        return hospedeService.atualizarHospede(id, hospede);
    }

    @DeleteMapping("/{id}")
    public void deletarHospede(@PathVariable int id) {
        hospedeService.deletarHospede(id);
    }
}
