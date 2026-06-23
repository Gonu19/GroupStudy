package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.Attendance;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Repository
public class JpaAttendanceRepository implements AttendanceRepository {

    private final EntityManager em;

    @Override
    public Attendance save(Attendance attendance) {
        em.persist(attendance);
        return attendance;
    }

    @Override
    public Attendance findById(Long id) {
        return em.find(Attendance.class, id);
    }

    @Override
    public List<Attendance> findByScheduleId(Long scheduleId) {
        return em.createQuery("select a from Attendance a where a.schedule.id = :scheduleId", Attendance.class)
                .setParameter("scheduleId", scheduleId)
                .getResultList();
    }

    @Override
    public List<Attendance> findByUserId(Long userId) {
        return em.createQuery("select a from Attendance a where a.user.id = :userId", Attendance.class)
                .setParameter("userId", userId)
                .getResultList();
    }
}