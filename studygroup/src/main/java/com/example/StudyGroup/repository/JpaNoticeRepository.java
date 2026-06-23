package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.Notice;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Repository
public class JpaNoticeRepository implements NoticeRepository {

    private final EntityManager em;

    @Override
    public Notice save(Notice notice) {
        em.persist(notice);
        return notice;
    }

    @Override
    public Notice findById(Long id) {
        return em.find(Notice.class, id);
    }

    @Override
    public List<Notice> findByGroupId(Long groupId) {
        return em.createQuery("select n from Notice n where n.studyGroup.id = :groupId", Notice.class)
                .setParameter("groupId", groupId)
                .getResultList();
    }
}