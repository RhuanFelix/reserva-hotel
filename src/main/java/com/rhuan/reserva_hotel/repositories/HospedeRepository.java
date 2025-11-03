package com.rhuan.reserva_hotel.repositories;

import com.rhuan.reserva_hotel.models.Hospede;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HospedeRepository extends JpaRepository<Hospede, Integer> {
}
