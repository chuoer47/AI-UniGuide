package com.example.consultant.service;

import com.example.consultant.pojo.Reservation;

public interface ReservationService {

    public void insertReservation(Reservation reservation);

    public Reservation getReservationByPhone(String phone);

}
