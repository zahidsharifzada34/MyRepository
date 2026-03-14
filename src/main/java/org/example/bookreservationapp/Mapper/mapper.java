package org.example.bookreservationapp.Mapper;

import org.example.bookreservationapp.dao.entity.ReservationEntity;
import org.example.bookreservationapp.dto.ReservationResponseDto;



public class mapper {
    public static ReservationResponseDto entitytoResponseDto(ReservationEntity reservation) {
        ReservationResponseDto response = new ReservationResponseDto();
        response.setId(reservation.getId());
        response.setUserId(reservation.getUserId());
        response.setBookId(reservation.getBookId());
        response.setStatus(reservation.getStatus());
        return response;
    }
}
