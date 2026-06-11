package com.javaguide.controller;

import com.javaguide.config.ResourceNotFoundException;
import com.javaguide.dto.ApiResponse;
import com.javaguide.dto.DtoConverter;
import com.javaguide.dto.KnowledgeCreateRequest;
import com.javaguide.dto.KnowledgeResponse;
import com.javaguide.dto.PageResponse;
import com.javaguide.entity.Knowledge;
import com.javaguide.service.KnowledgeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/knowledge")
public class KnowledgeController {

    private final KnowledgeService knowledgeService;

    public KnowledgeController(KnowledgeService knowledgeService) {
        this.knowledgeService = knowledgeService;
    }

    @GetMapping("/paged")
    public ResponseEntity<ApiResponse<PageResponse<KnowledgeResponse>>> getAllKnowledgePaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<KnowledgeResponse> result = knowledgeService.getAllKnowledgePaged(page, size);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<KnowledgeResponse>>> getAllKnowledge() {
        List<KnowledgeResponse> result = knowledgeService.getAllKnowledge().stream()
                .map(DtoConverter::toKnowledgeResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<KnowledgeResponse>> getKnowledgeById(@PathVariable Long id) {
        Knowledge knowledge = knowledgeService.getKnowledgeById(id);
        if (knowledge == null) {
            throw new ResourceNotFoundException("知识", id);
        }
        return ResponseEntity.ok(ApiResponse.success(DtoConverter.toKnowledgeResponse(knowledge)));
    }

    @GetMapping("/category/{category}/paged")
    public ResponseEntity<ApiResponse<PageResponse<KnowledgeResponse>>> getKnowledgeByCategoryPaged(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<KnowledgeResponse> result = knowledgeService.getKnowledgeByCategoryPaged(category, page, size);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<KnowledgeResponse>>> getKnowledgeByCategory(@PathVariable String category) {
        List<KnowledgeResponse> result = knowledgeService.getKnowledgeByCategory(category).stream()
                .map(DtoConverter::toKnowledgeResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/search/paged")
    public ResponseEntity<ApiResponse<PageResponse<KnowledgeResponse>>> searchKnowledgePaged(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<KnowledgeResponse> result = knowledgeService.searchKnowledgePaged(keyword, page, size);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<KnowledgeResponse>>> searchKnowledge(@RequestParam String keyword) {
        List<KnowledgeResponse> result = knowledgeService.searchKnowledge(keyword).stream()
                .map(DtoConverter::toKnowledgeResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<KnowledgeResponse>> createKnowledge(@Valid @RequestBody KnowledgeCreateRequest request) {
        Knowledge knowledge = new Knowledge();
        knowledge.setTitle(request.getTitle());
        knowledge.setContent(request.getContent());
        knowledge.setCategory(request.getCategory());
        knowledge.setTags(request.getTags());
        
        Knowledge created = knowledgeService.createKnowledge(knowledge);
        return ResponseEntity.ok(ApiResponse.success("创建成功", DtoConverter.toKnowledgeResponse(created)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<KnowledgeResponse>> updateKnowledge(@PathVariable Long id, @RequestBody Knowledge knowledge) {
        Knowledge updated = knowledgeService.updateKnowledge(id, knowledge);
        if (updated == null) {
            throw new ResourceNotFoundException("知识", id);
        }
        return ResponseEntity.ok(ApiResponse.success("更新成功", DtoConverter.toKnowledgeResponse(updated)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteKnowledge(@PathVariable Long id) {
        knowledgeService.deleteKnowledge(id);
        return ResponseEntity.ok(ApiResponse.success("删除成功", null));
    }
}
