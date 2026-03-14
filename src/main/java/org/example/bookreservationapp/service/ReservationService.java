package org.example.bookreservationapp.service;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.apache.catalina.mapper.Mapper;
import org.example.bookreservationapp.Mapper.mapper;
import org.example.bookreservationapp.dao.entity.ReservationEntity;
import org.example.bookreservationapp.dao.repository.BookRepository;
import org.example.bookreservationapp.dao.repository.ReservationRepository;
import org.example.bookreservationapp.dao.repository.UserRepository;
import org.example.bookreservationapp.dto.ReservationResponseDto;
import org.springframework.stereotype.Service;


@Getter
@Setter
@RequiredArgsConstructor
@Service
public class ReservationService {
    private final BookRepository bookRepository;
    private final ReservationRepository reservationRepository;
    private final UserRepository userrepository;

    public ReservationResponseDto approveReservation(Long reservationId) {
        ReservationEntity reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Rezervasiya not found " + reservationId));

        if (!"PENDING".equals(reservation.getStatus())) {
            throw new RuntimeException("Rezervasiya not approved");
        }

        reservation.setStatus("APPROVED");
        ReservationEntity saved = reservationRepository.save(reservation);
        return mapper.entitytoResponseDto(saved);
    }

    public ReservationResponseDto rejectReservation(Long reservationId) {
        ReservationEntity reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Rezervasiya not found " + reservationId));

        if (!"PENDING".equals(reservation.getStatus())) {
            throw new RuntimeException("Rezervasiya not rejected");
        }

        reservation.setStatus("REJECTED");
        ReservationEntity saved = reservationRepository.save(reservation);
        return mapper.entitytoResponseDto(saved);
    }

}
