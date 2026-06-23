package com.example.StudyGroup.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users") // 테이블 명 설정
@Getter
@Setter
@NoArgsConstructor
/*
 1. 빈 객체를 인스턴스화 한 뒤에 내부 필드에 값을 주입해야 함, 이 때 파라미터가 있는 생성자만 존재한다면 Spring boot가 객체를 초기화해야 할지 판단할 수 없기에 파라미터가 없는 기본 생성자 필요
 2. 지연 로딩 기법 활용 시, 연관된 다른 데이터들을 당장 호출하지 않고, 실제 데이터가 호출될 때 까지 미룸. 이를 위해 원본 Entity 클래스를 상속받은 가짜 객체를 메모리에 임시로 배정.
  이때 자식 클래스가 호출될 때 부모 클래스(Entity)의 기본 생성자를 반드시 호출해야됨
*/
public class User {
    @Id
    @GeneratedValue
    @Column(name = "userId")
    private Long id; //User.Id

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    public User(String email, String password, String name) {
        // 내부 키 제외한 생성자(캡슐화 목적)
        this.email = email;
        this.password = password;
        this.name = name;
    }
}