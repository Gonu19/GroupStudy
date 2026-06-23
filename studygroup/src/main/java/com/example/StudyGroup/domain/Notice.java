package com.example.StudyGroup.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "notice")
@Getter
@Setter
@NoArgsConstructor
public class Notice {

    @Id
    @GeneratedValue
    @Column(name = "notice_id")
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String content;

    @ManyToOne(fetch = FetchType.LAZY) //그룹은 여러 개의 공지사항을 올릴 수 있음
    @JoinColumn(name = "group_id", nullable = false)
    private StudyGroup studyGroup;

    @ManyToOne(fetch = FetchType.LAZY) //한 유저가 여러개의 공지사항 등록 가능
    @JoinColumn(name = "writer_id", nullable = false)
    private User writer;

    public Notice(String title, String content, StudyGroup studyGroup, User writer) {
        this.title = title;
        this.content = content;
        this.studyGroup = studyGroup;
        this.writer = writer;
    } // 내부 키 제외한 생성자(캡슐화 목적)
}