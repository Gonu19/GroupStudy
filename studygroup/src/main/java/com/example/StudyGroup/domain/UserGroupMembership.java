package com.example.StudyGroup.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_group_membership")
@Getter
@Setter
@NoArgsConstructor
public class UserGroupMembership {

    @Id
    @GeneratedValue
    @Column(name = "membership_id")
    private Long id;

    /*User와 Group간 다 대 다 매칭을 조인 테이블을 통해 연결*/
    @ManyToOne(fetch = FetchType.LAZY) //지연 로딩
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY) //지연 로딩
    @JoinColumn(name = "group_id", nullable = false)
    private StudyGroup studyGroup;

    @Column(nullable = false)
    private LocalDateTime joinedTime;

    public UserGroupMembership(User user, StudyGroup studyGroup) {
        // 내부 키 제외한 생성자(캡슐화 목적)
        this.user = user;
        this.studyGroup = studyGroup;
        this.joinedTime = LocalDateTime.now();
    }
}