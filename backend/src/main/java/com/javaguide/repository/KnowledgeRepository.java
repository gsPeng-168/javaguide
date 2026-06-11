package com.javaguide.repository;

import com.javaguide.entity.Knowledge;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface KnowledgeRepository extends JpaRepository<Knowledge, Long> {

    Page<Knowledge> findByCategory(String category, Pageable pageable);
    
    Page<Knowledge> findByTitleContainingIgnoreCase(String keyword, Pageable pageable);
    
    List<Knowledge> findByCategory(String category);
    
    List<Knowledge> findByTitleContainingIgnoreCase(String keyword);
}
