package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.UserGroupMembership;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Repository
public class JpaUserGroupMembershipRepository implements UserGroupMembershipRepository {

    private final EntityManager em;

    @Override
    public UserGroupMembership save(UserGroupMembership membership) {
        em.persist(membership);
        return membership;
    }

    @Override
    public UserGroupMembership findById(Long id) {
        return em.find(UserGroupMembership.class, id);
    }

    @Override
    public List<UserGroupMembership> findByUserId(Long userId) {
        /* SQL처럼 직접 테이블을 JOIN 하는 대신, 'm.user.id' 처럼 객체 참조를 점(.)으로 탐색 */
        return em.createQuery("select m from UserGroupMembership m where m.user.id = :userId", UserGroupMembership.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    @Override
    public List<UserGroupMembership> findByGroupId(Long groupId) {
        // Entity 필드명에 맞춰 m.studyGroup.id 로 탐색
        return em.createQuery("select m from UserGroupMembership m where m.studyGroup.id = :groupId", UserGroupMembership.class)
                .setParameter("groupId", groupId)
                .getResultList();
    }
}