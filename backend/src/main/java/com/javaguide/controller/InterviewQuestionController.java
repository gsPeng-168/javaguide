package com.javaguide.controller;

import com.javaguide.config.ResourceNotFoundException;
import com.javaguide.dto.ApiResponse;
import com.javaguide.dto.DtoConverter;
import com.javaguide.dto.InterviewQuestionResponse;
import com.javaguide.dto.PageResponse;
import com.javaguide.entity.InterviewQuestion;
import com.javaguide.service.InterviewQuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/interview")
public class InterviewQuestionController {

    private final InterviewQuestionService questionService;

    public InterviewQuestionController(InterviewQuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/paged")
    public ResponseEntity<ApiResponse<PageResponse<InterviewQuestionResponse>>> getAllQuestionsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<InterviewQuestionResponse> result = questionService.getAllQuestionsPaged(page, size);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<InterviewQuestionResponse>>> getAllQuestions() {
        List<InterviewQuestionResponse> result = questionService.getAllQuestions().stream()
                .map(DtoConverter::toInterviewQuestionResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InterviewQuestionResponse>> getQuestionById(@PathVariable Long id) {
        InterviewQuestion question = questionService.getQuestionById(id);
        if (question == null) {
            throw new ResourceNotFoundException("面试题", id);
        }
        return ResponseEntity.ok(ApiResponse.success(DtoConverter.toInterviewQuestionResponse(question)));
    }

    @GetMapping("/category/{category}/paged")
    public ResponseEntity<ApiResponse<PageResponse<InterviewQuestionResponse>>> getQuestionsByCategoryPaged(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<InterviewQuestionResponse> result = questionService.getQuestionsByCategoryPaged(category, page, size);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<InterviewQuestionResponse>>> getQuestionsByCategory(@PathVariable String category) {
        List<InterviewQuestionResponse> result = questionService.getQuestionsByCategory(category).stream()
                .map(DtoConverter::toInterviewQuestionResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/difficulty/{difficulty}/paged")
    public ResponseEntity<ApiResponse<PageResponse<InterviewQuestionResponse>>> getQuestionsByDifficultyPaged(
            @PathVariable String difficulty,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<InterviewQuestionResponse> result = questionService.getQuestionsByDifficultyPaged(difficulty, page, size);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<ApiResponse<List<InterviewQuestionResponse>>> getQuestionsByDifficulty(@PathVariable String difficulty) {
        List<InterviewQuestionResponse> result = questionService.getQuestionsByDifficulty(difficulty).stream()
                .map(DtoConverter::toInterviewQuestionResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/search/paged")
    public ResponseEntity<ApiResponse<PageResponse<InterviewQuestionResponse>>> searchQuestionsPaged(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<InterviewQuestionResponse> result = questionService.searchQuestionsPaged(keyword, page, size);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<InterviewQuestionResponse>>> searchQuestions(@RequestParam String keyword) {
        List<InterviewQuestionResponse> result = questionService.searchQuestions(keyword).stream()
                .map(DtoConverter::toInterviewQuestionResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<InterviewQuestionResponse>> createQuestion(@RequestBody InterviewQuestion question) {
        InterviewQuestion created = questionService.createQuestion(question);
        return ResponseEntity.ok(ApiResponse.success("创建成功", DtoConverter.toInterviewQuestionResponse(created)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<InterviewQuestionResponse>> updateQuestion(@PathVariable Long id, @RequestBody InterviewQuestion question) {
        InterviewQuestion updated = questionService.updateQuestion(id, question);
        if (updated == null) {
            throw new ResourceNotFoundException("面试题", id);
        }
        return ResponseEntity.ok(ApiResponse.success("更新成功", DtoConverter.toInterviewQuestionResponse(updated)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.ok(ApiResponse.success("删除成功", null));
    }
}
