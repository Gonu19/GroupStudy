package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.StudyGroup;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaStudyGroupRepository implements StudyGroupRepository {

    private final EntityManager em;

    @Override
    public StudyGroup save(StudyGroup group) {
        em.persist(group);
        return group;
    }
    //Group 저장

    @Override
    public StudyGroup findById(Long id) {
        return em.find(StudyGroup.class, id);
    }
    //Group_id로 찾기

    @Override
    public List<StudyGroup> findAll() {
        return em.createQuery("select g from StudyGroup g", StudyGroup.class)
                .getResultList();
    }
    // Group 전부 찾기
}