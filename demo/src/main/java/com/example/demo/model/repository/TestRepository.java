package com.example.demo.model.repository;

import org.springframework.data.jpa.repository.JpaRepository; // JPA 필수 등록
import org.springframework.stereotype.Repository; // 빈 등록
import com.example.demo.model.domain.TestDB; // 도메인 연동

@Repository // 리포지토리 등록
public interface TestRepository extends JpaRepository<TestDB, Long> {

    // 이름으로 TestDB 단건 조회
    TestDB findByName(String name);
}