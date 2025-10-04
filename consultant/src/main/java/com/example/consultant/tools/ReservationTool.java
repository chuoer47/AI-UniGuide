package com.example.consultant.tools;

import com.example.consultant.pojo.Reservation;
import com.example.consultant.service.ReservationService;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ReservationTool {
    @Autowired
    private ReservationService reservationService;


    /**
     * 插入预约信息
     *
     * @param name              预约人姓名
     * @param gender            预约人性别
     * @param phone             预约人电话
     * @param province          省份
     * @param communicationTime 沟通时间 (格式: YYYY-MM-DDTHH:MM:SS)
     * @param estimatedScore    预估分数
     */
    @Tool("预约志愿填报服务")
    public void insertReservation(
            @P("预约人姓名") String name,
            @P("预约人性别") String gender,
            @P("预约人电话") String phone,
            @P("考生省份") String province,
            @P("预约沟通时间 (格式: YYYY-MM-DDTHH:MM:SS)") String communicationTime,
            @P("预估分数") Integer estimatedScore
    ) {
        Reservation reservation = new Reservation(
                null,
                name,
                gender,
                phone,
                LocalDateTime.parse(communicationTime),
                province,
                estimatedScore
        );
        reservationService.insertReservation(reservation);
    }

    @Tool("根据电话查询预约信息服务")
    public Reservation getReservationByPhone(
            @P("预约人电话") String phone
    ) {
        return reservationService.getReservationByPhone(phone);
    }

}
