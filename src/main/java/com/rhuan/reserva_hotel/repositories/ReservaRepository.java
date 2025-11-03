package com.rhuan.reserva_hotel.repositories;

import com.rhuan.reserva_hotel.models.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
}
