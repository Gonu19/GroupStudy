package com.example.StudyGroup.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "attendance")
@Getter
@Setter
@NoArgsConstructor
public class Attendance {
    public enum AttendanceStatus {
        ATTEND,  // 참석
        ABSENT,  // 불참
        PENDING  // 대기 (초기 상태)
    }

    @Id
    @GeneratedValue
    @Column(name = "attendance_id")
    private Long id;

    @Enumerated(EnumType.STRING)
    // enum AttendanceStatus에 정의된 문자열 이름 자체를 매핑하는 어노테이션
    // 후에 비지니스 요구사항이 변할 것을 대비해 String으로 매핑
    @Column(nullable = false)
    private AttendanceStatus status;

    @ManyToOne(fetch = FetchType.LAZY) /*각각의 스케줄에 대해 체크하기에 Schedule과 다대일관계*/
    @JoinColumn(name = "schedule_id", nullable = false)
    private Schedule schedule;

    @ManyToOne(fetch = FetchType.LAZY)/*유저는 그룹에 생성된 여러 일정에 참여할 수 있으니 다대일 관계*/
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Attendance(AttendanceStatus status, Schedule schedule, User user) {
        this.status = status;
        this.schedule = schedule;
        this.user = user;
    } // 내부 키 제외한 생성자(캡슐화 목적)
}