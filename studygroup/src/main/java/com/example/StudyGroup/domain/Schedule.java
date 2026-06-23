package com.example.StudyGroup.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "schedule")
@Getter
@Setter
@NoArgsConstructor
public class Schedule {

    @Id
    @GeneratedValue
    @Column(name = "schedule_id")
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private LocalDateTime date;

    @ManyToOne(fetch = FetchType.LAZY) //지연로딩, Group과 다대일 관계
    @JoinColumn(name = "group_id", nullable = false)
    private StudyGroup studyGroup;


    public Schedule(String title, LocalDateTime date, StudyGroup studyGroup) {
    //내부 키를 제외한 생성자(캡슐화 목적)
        this.title = title;
        this.date = date;
        this.studyGroup = studyGroup;
    }
}