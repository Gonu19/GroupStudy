package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.StudyGroup;
import java.util.List;

public interface StudyGroupRepository {
    StudyGroup save(StudyGroup group);
    // group 저장

    StudyGroup findById(Long id);
    //id로 Group 저장

    List<StudyGroup> findAll();
    //Group 모두 찾기
}