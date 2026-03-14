package org.example.bookreservationapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ReservationResponseDto{
private Long id;
private Long userId;
private Long bookId;
private String status;
private LocalDateTime time;
}
