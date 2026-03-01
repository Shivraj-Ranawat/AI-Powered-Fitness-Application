package com.fitness.aiservices.service;

import com.fitness.aiservices.model.Recommendation;
import com.fitness.aiservices.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;
    public List<Recommendation> getUserRecommendation(String userId){
        return recommendationRepository.findByUserId(userId);

    }


    public Recommendation getActivityRecommendation(String activityId){
        return recommendationRepository.findByActivityId(activityId)
                .orElseThrow(()->new RuntimeException(" " +
                        "No Recommendation found With this activityId"+ activityId));

    }
}
