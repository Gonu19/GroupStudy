package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.User;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.List;

@Slf4j // Logging 어노테이션
@RequiredArgsConstructor // final이 선언된 필드의 생성자를 자동 생성하여 Constructor Injection 수행
@Repository // Spring Bean으로 등록
public class JpaUserRepository implements UserRepository {

    // Spring Boot가 생성자를 통해 entityManager 주입
    private final EntityManager em;

    @Override
    public User save(User user) {
        // User 객체를 Persistence Context에 등록
        // commit 되면 DB에 INSERT SQL 쿼리가 전송됨
        em.persist(user);
        return user;
    }

    @Override
    public User findById(Long id) {
        // DB PK(id)로 조회
        return em.find(User.class, id);
    }

    @Override
    public List<User> findAll() {
        // JPQL(Java Persistence Query Language)을 사용하여 조회
        return em.createQuery("select u from User u", User.class)
                .getResultList(); // 결과가 없으면 Exception이 아닌 '빈 리스트(Empty List)'를 반환하여 안전함
    }

    @Override
    public User findByEmail(String email) {
        // 파라미터 바인딩(:email)을 통해 해커의 악의적인 SQL Injection 공격을 원천 차단함
        return em.createQuery("select u from User u where u.email = :email", User.class)
                .setParameter("email", email)
                .getSingleResult();
        /*
         * getSingleResult()의 특성:
         * 1. 조건에 맞는 결과가 아예 없으면 -> NoResultException 발생
         * 2. 조건에 맞는 결과가 2개 이상이면 -> NonUniqueResultException 발생
         * Service에서 try-catch 필요
         */
    }
}