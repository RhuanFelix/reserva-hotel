package com.rhuan.reserva_hotel.services;

import com.rhuan.reserva_hotel.models.Quarto;
import com.rhuan.reserva_hotel.repositories.QuartoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuartoService {
    @Autowired
    private QuartoRepository quartoRepository;

    public Quarto cadastrarQuarto(Quarto quarto) {
        System.out.println("O quarto foi adicionado ao hotel.");
        return quartoRepository.save(quarto);
    }

    public List<Quarto> listarTodosOsQuartos() {
        return quartoRepository.findAll();
    }

    public Optional<Quarto> buscarQuartoPorId(int id) {
        Optional<Quarto> quarto = quartoRepository.findById(id);
        String resultado = quarto.isEmpty() ? "O quarto não existe." : "Quarto encontrado.";
        System.out.println(resultado);
        return quarto;
    }

    public Quarto atualizarPrecoPorNoite(int id, Quarto atualizarQuarto) {
        Quarto quarto = buscarQuartoPorId(id).orElseThrow();
        quarto.setPrecoPorNoite(atualizarQuarto.getPrecoPorNoite());
        System.out.printf("O preço do quarto foi atualizado para R$%.2f.\n", quarto.getPrecoPorNoite());
        return quartoRepository.save(quarto);
    }

    public void deletarQuarto(int id) {
        Quarto quarto = buscarQuartoPorId(id).orElseThrow();
        System.out.println("Quarto deletado.");
        quartoRepository.delete(quarto);
    }
}
