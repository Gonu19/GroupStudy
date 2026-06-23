package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.User;
import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    //유저 저장

    User findById(Long id);
    /*id로 유저 검색
    <Optional>User로도 사용가능
    1. null 반환시 이를 반드시 핸들링
    2. 같은 함수형 메서드 체이닝 가능
    3. Optional<User>는 결과가 없을 수도 있다는 의미 전달
    */
    List<User> findAll();
    //모두 탐색

    User findByEmail(String email);
    //email로 유저 검색
}