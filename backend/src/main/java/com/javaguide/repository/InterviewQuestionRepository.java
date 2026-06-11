package com.javaguide.repository;

import com.javaguide.entity.InterviewQuestion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InterviewQuestionRepository extends JpaRepository<InterviewQuestion, Long> {

    Page<InterviewQuestion> findByCategory(String category, Pageable pageable);
    
    Page<InterviewQuestion> findByDifficulty(String difficulty, Pageable pageable);
    
    Page<InterviewQuestion> findByQuestionContainingIgnoreCase(String keyword, Pageable pageable);
    
    List<InterviewQuestion> findByCategory(String category);

    List<InterviewQuestion> findByDifficulty(String difficulty);

    List<InterviewQuestion> findByQuestionContainingIgnoreCase(String keyword);
}
