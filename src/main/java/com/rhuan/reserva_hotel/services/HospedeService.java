package com.rhuan.reserva_hotel.services;

import com.rhuan.reserva_hotel.models.Hospede;
import com.rhuan.reserva_hotel.repositories.HospedeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HospedeService {
    @Autowired
    private HospedeRepository hospedeRepository;

    public Hospede cadastrarHospede(Hospede hospede) {
        System.out.printf("O hóspede %s foi adicionado no banco de dados.\n", hospede.getNome());
        return hospedeRepository.save(hospede);
    }

    public List<Hospede> listarTodosOsHospedes() {
        return hospedeRepository.findAll();
    }
    public Optional<Hospede> buscarHospedePorId(int id) {
        Optional<Hospede> hospede = hospedeRepository.findById(id);
        String resultado = hospede.isEmpty() ? "O hóspede não existe." : "Hóspede encontrado.";
        System.out.println(resultado);
        return hospede;
    }

    public Hospede atualizarHospede(int id, Hospede atualizarHospede) {
        Hospede hospede = buscarHospedePorId(id).orElseThrow();
        hospede.setNome(atualizarHospede.getNome());
        hospede.setEmail(atualizarHospede.getEmail());
        System.out.println("Hóspede atualizado.");
        return hospedeRepository.save(hospede);
    }

    public void deletarHospede(int id) {
        Hospede hospede = buscarHospedePorId(id).orElseThrow();
        System.out.printf("O hóspede %s foi deletado.", hospede.getNome());
        hospedeRepository.delete(hospede);
    }
}
