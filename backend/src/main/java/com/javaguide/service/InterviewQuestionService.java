package com.javaguide.service;

import com.javaguide.dto.DtoConverter;
import com.javaguide.dto.InterviewQuestionResponse;
import com.javaguide.dto.PageResponse;
import com.javaguide.entity.InterviewQuestion;
import com.javaguide.repository.InterviewQuestionRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InterviewQuestionService {

    private final InterviewQuestionRepository questionRepository;

    public InterviewQuestionService(InterviewQuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public PageResponse<InterviewQuestionResponse> getAllQuestionsPaged(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<InterviewQuestion> questionPage = questionRepository.findAll(pageable);
        
        List<InterviewQuestionResponse> content = questionPage.getContent().stream()
                .map(DtoConverter::toInterviewQuestionResponse)
                .collect(Collectors.toList());
        
        return new PageResponse<>(content, questionPage.getNumber(), questionPage.getSize(),
                questionPage.getTotalElements(), questionPage.getTotalPages(),
                questionPage.isFirst(), questionPage.isLast());
    }

    @Cacheable(value = "interview", key = "'all'")
    public List<InterviewQuestion> getAllQuestions() {
        return questionRepository.findAll();
    }

    @Cacheable(value = "interview", key = "#id")
    public InterviewQuestion getQuestionById(Long id) {
        return questionRepository.findById(id).orElse(null);
    }

    public PageResponse<InterviewQuestionResponse> getQuestionsByCategoryPaged(String category, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<InterviewQuestion> questionPage = questionRepository.findByCategory(category, pageable);
        
        List<InterviewQuestionResponse> content = questionPage.getContent().stream()
                .map(DtoConverter::toInterviewQuestionResponse)
                .collect(Collectors.toList());
        
        return new PageResponse<>(content, questionPage.getNumber(), questionPage.getSize(),
                questionPage.getTotalElements(), questionPage.getTotalPages(),
                questionPage.isFirst(), questionPage.isLast());
    }

    @Cacheable(value = "interview", key = "'category:' + #category")
    public List<InterviewQuestion> getQuestionsByCategory(String category) {
        return questionRepository.findByCategory(category);
    }

    public PageResponse<InterviewQuestionResponse> getQuestionsByDifficultyPaged(String difficulty, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<InterviewQuestion> questionPage = questionRepository.findByDifficulty(difficulty, pageable);
        
        List<InterviewQuestionResponse> content = questionPage.getContent().stream()
                .map(DtoConverter::toInterviewQuestionResponse)
                .collect(Collectors.toList());
        
        return new PageResponse<>(content, questionPage.getNumber(), questionPage.getSize(),
                questionPage.getTotalElements(), questionPage.getTotalPages(),
                questionPage.isFirst(), questionPage.isLast());
    }

    @Cacheable(value = "interview", key = "'difficulty:' + #difficulty")
    public List<InterviewQuestion> getQuestionsByDifficulty(String difficulty) {
        return questionRepository.findByDifficulty(difficulty);
    }

    public PageResponse<InterviewQuestionResponse> searchQuestionsPaged(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<InterviewQuestion> questionPage = questionRepository.findByQuestionContainingIgnoreCase(keyword, pageable);
        
        List<InterviewQuestionResponse> content = questionPage.getContent().stream()
                .map(DtoConverter::toInterviewQuestionResponse)
                .collect(Collectors.toList());
        
        return new PageResponse<>(content, questionPage.getNumber(), questionPage.getSize(),
                questionPage.getTotalElements(), questionPage.getTotalPages(),
                questionPage.isFirst(), questionPage.isLast());
    }

    public List<InterviewQuestion> searchQuestions(String keyword) {
        return questionRepository.findByQuestionContainingIgnoreCase(keyword);
    }

    @CacheEvict(value = "interview", allEntries = true)
    public InterviewQuestion createQuestion(InterviewQuestion question) {
        return questionRepository.save(question);
    }

    @CachePut(value = "interview", key = "#id")
    @CacheEvict(value = "interview", key = "'all'", condition = "#result != null")
    public InterviewQuestion updateQuestion(Long id, InterviewQuestion question) {
        InterviewQuestion existing = questionRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setQuestion(question.getQuestion());
            existing.setAnswer(question.getAnswer());
            existing.setDifficulty(question.getDifficulty());
            existing.setCategory(question.getCategory());
            existing.setTags(question.getTags());
            existing.setCompanyName(question.getCompanyName());
            return questionRepository.save(existing);
        }
        return null;
    }

    @CacheEvict(value = "interview", allEntries = true)
    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }
}
