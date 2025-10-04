package com.example.consultant.service.impl;

import com.example.consultant.mapper.ReservationMapper;
import com.example.consultant.pojo.Reservation;
import com.example.consultant.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationMapper reservationMapper;

    @Override
    public void insertReservation(Reservation reservation) {
        reservationMapper.insertReservation(reservation);
    }

    @Override
    public Reservation getReservationByPhone(String phone) {
        return reservationMapper.getReservationByPhone(phone);
    }
}
