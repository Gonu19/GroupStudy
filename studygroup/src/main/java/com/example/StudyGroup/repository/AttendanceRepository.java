package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.Attendance;
import java.util.List;

public interface AttendanceRepository {
    Attendance save(Attendance attendance);
    //참석여부 등록

    Attendance findById(Long id);
    //id로 참석여부 조회

    List<Attendance> findByScheduleId(Long scheduleId);
    //scheduleId로 창여여부 모두 가져오기

    List<Attendance> findByUserId(Long userId);
    //userId로 유저의 모든 참여여부 기록 가져오기
}