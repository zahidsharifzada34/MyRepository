package org.example.bookreservationapp.dao.repository;

import org.example.bookreservationapp.dao.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<ReservationEntity,Long> {
}
