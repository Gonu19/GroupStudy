package com.example.StudyGroup.repository;

import com.example.StudyGroup.domain.Notice;
import java.util.List;

public interface NoticeRepository {
    Notice save(Notice notice);
    // 공지 등록

    Notice findById(Long id);
    //공지 id로 조회

    List<Notice> findByGroupId(Long groupId);
    //Group에 있는 공지 모두 가져오기
}