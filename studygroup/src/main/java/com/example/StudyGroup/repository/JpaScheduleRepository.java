package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.Schedule;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Repository
public class JpaScheduleRepository implements ScheduleRepository {

    private final EntityManager em;

    @Override
    public Schedule save(Schedule schedule) {
        em.persist(schedule);
        return schedule;
    }

    @Override
    public Schedule findById(Long id) {
        return em.find(Schedule.class, id);
    }

    @Override
    public List<Schedule> findByGroupId(Long groupId) {
        return em.createQuery("select s from Schedule s where s.studyGroup.id = :groupId", Schedule.class)
                .setParameter("groupId", groupId)
                .getResultList();
    }
}