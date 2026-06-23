package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.UserGroupMembership;
import java.util.List;

public interface UserGroupMembershipRepository {
    UserGroupMembership save(UserGroupMembership membership);
    //저장

    UserGroupMembership findById(Long id);
    //ID로 조회

    List<UserGroupMembership> findByUserId(Long userId);
    //userId로 가입된 Group 정보 가저오기

    List<UserGroupMembership> findByGroupId(Long groupId);
    //Group로 가입된 User 정보 가져오기
}