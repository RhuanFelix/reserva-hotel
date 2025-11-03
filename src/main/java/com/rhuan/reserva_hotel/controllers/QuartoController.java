package com.rhuan.reserva_hotel.controllers;

import com.rhuan.reserva_hotel.models.Quarto;
import com.rhuan.reserva_hotel.services.QuartoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/quarto")
public class QuartoController {
    @Autowired
    private QuartoService quartoService;

    @PostMapping
    public Quarto cadastrarQuarto(@RequestBody Quarto quarto) {
        return quartoService.cadastrarQuarto(quarto);
    }

    @GetMapping
    public List<Quarto> listarTodosOsQuartos() {
        return quartoService.listarTodosOsQuartos();
    }

    @GetMapping("/{id}")
    public Optional<Quarto> buscarQuartoPorId(@PathVariable int id) {
        return quartoService.buscarQuartoPorId(id);
    }

    @PutMapping("/{id}")
    public Quarto atualizarPrecoPorNoite(@PathVariable int id, @RequestBody Quarto quarto) {
        return quartoService.atualizarPrecoPorNoite(id, quarto);
    }

    @DeleteMapping("/{id}")
    public void deletarQuarto(@PathVariable int id) {
        quartoService.deletarQuarto(id);
    }
}
