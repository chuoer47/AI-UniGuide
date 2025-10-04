package com.example.consultant.mapper;

import com.example.consultant.pojo.Reservation;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ReservationMapper {

    void updateReservation(Reservation reservation);

    void insertReservation(Reservation reservation);

    Reservation getReservationByPhone(String phone);
}
