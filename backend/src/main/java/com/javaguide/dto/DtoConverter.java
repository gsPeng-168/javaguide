package com.javaguide.dto;

import com.javaguide.entity.InterviewQuestion;
import com.javaguide.entity.Knowledge;
import com.javaguide.entity.User;

public class DtoConverter {

    public static UserResponse toUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreatedAt());
        return response;
    }

    public static KnowledgeResponse toKnowledgeResponse(Knowledge knowledge) {
        KnowledgeResponse response = new KnowledgeResponse();
        response.setId(knowledge.getId());
        response.setTitle(knowledge.getTitle());
        response.setContent(knowledge.getContent());
        response.setCategory(knowledge.getCategory());
        response.setTags(knowledge.getTags());
        response.setCreatedAt(knowledge.getCreatedAt());
        response.setUpdatedAt(knowledge.getUpdatedAt());
        return response;
    }

    public static InterviewQuestionResponse toInterviewQuestionResponse(InterviewQuestion question) {
        InterviewQuestionResponse response = new InterviewQuestionResponse();
        response.setId(question.getId());
        response.setQuestion(question.getQuestion());
        response.setAnswer(question.getAnswer());
        response.setCategory(question.getCategory());
        response.setDifficulty(question.getDifficulty());
        response.setCreatedAt(question.getCreatedAt());
        return response;
    }
}
