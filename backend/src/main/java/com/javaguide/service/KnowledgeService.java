package com.javaguide.service;

import com.javaguide.dto.DtoConverter;
import com.javaguide.dto.KnowledgeResponse;
import com.javaguide.dto.PageResponse;
import com.javaguide.entity.Knowledge;
import com.javaguide.repository.KnowledgeRepository;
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
public class KnowledgeService {

    private final KnowledgeRepository knowledgeRepository;

    public KnowledgeService(KnowledgeRepository knowledgeRepository) {
        this.knowledgeRepository = knowledgeRepository;
    }

    public PageResponse<KnowledgeResponse> getAllKnowledgePaged(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Knowledge> knowledgePage = knowledgeRepository.findAll(pageable);
        
        List<KnowledgeResponse> content = knowledgePage.getContent().stream()
                .map(DtoConverter::toKnowledgeResponse)
                .collect(Collectors.toList());
        
        return new PageResponse<>(content, knowledgePage.getNumber(), knowledgePage.getSize(),
                knowledgePage.getTotalElements(), knowledgePage.getTotalPages(),
                knowledgePage.isFirst(), knowledgePage.isLast());
    }

    @Cacheable(value = "knowledge", key = "'all'")
    public List<Knowledge> getAllKnowledge() {
        return knowledgeRepository.findAll();
    }

    @Cacheable(value = "knowledge", key = "#id")
    public Knowledge getKnowledgeById(Long id) {
        return knowledgeRepository.findById(id).orElse(null);
    }

    public PageResponse<KnowledgeResponse> getKnowledgeByCategoryPaged(String category, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Knowledge> knowledgePage = knowledgeRepository.findByCategory(category, pageable);
        
        List<KnowledgeResponse> content = knowledgePage.getContent().stream()
                .map(DtoConverter::toKnowledgeResponse)
                .collect(Collectors.toList());
        
        return new PageResponse<>(content, knowledgePage.getNumber(), knowledgePage.getSize(),
                knowledgePage.getTotalElements(), knowledgePage.getTotalPages(),
                knowledgePage.isFirst(), knowledgePage.isLast());
    }

    @Cacheable(value = "knowledge", key = "'category:' + #category")
    public List<Knowledge> getKnowledgeByCategory(String category) {
        return knowledgeRepository.findByCategory(category);
    }

    public PageResponse<KnowledgeResponse> searchKnowledgePaged(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Knowledge> knowledgePage = knowledgeRepository.findByTitleContainingIgnoreCase(keyword, pageable);
        
        List<KnowledgeResponse> content = knowledgePage.getContent().stream()
                .map(DtoConverter::toKnowledgeResponse)
                .collect(Collectors.toList());
        
        return new PageResponse<>(content, knowledgePage.getNumber(), knowledgePage.getSize(),
                knowledgePage.getTotalElements(), knowledgePage.getTotalPages(),
                knowledgePage.isFirst(), knowledgePage.isLast());
    }

    public List<Knowledge> searchKnowledge(String keyword) {
        return knowledgeRepository.findByTitleContainingIgnoreCase(keyword);
    }

    @CacheEvict(value = "knowledge", allEntries = true)
    public Knowledge createKnowledge(Knowledge knowledge) {
        return knowledgeRepository.save(knowledge);
    }

    @CachePut(value = "knowledge", key = "#id")
    @CacheEvict(value = "knowledge", key = "'all'", condition = "#result != null")
    public Knowledge updateKnowledge(Long id, Knowledge knowledge) {
        Knowledge existing = knowledgeRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setTitle(knowledge.getTitle());
            existing.setContent(knowledge.getContent());
            existing.setCategory(knowledge.getCategory());
            existing.setTags(knowledge.getTags());
            return knowledgeRepository.save(existing);
        }
        return null;
    }

    @CacheEvict(value = "knowledge", allEntries = true)
    public void deleteKnowledge(Long id) {
        knowledgeRepository.deleteById(id);
    }
}
