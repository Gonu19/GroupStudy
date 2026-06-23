package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.Schedule;
import java.util.List;

public interface ScheduleRepository {
    Schedule save(Schedule schedule);
    // 스케줄 등록

    Schedule findById(Long id);
    // id로 스케줄 가져오기

    List<Schedule> findByGroupId(Long groupId);
    // Group로 0-
}