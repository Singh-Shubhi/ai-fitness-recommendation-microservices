package com.fitness.aiservices.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.fitness.aiservices.modal.Recommendation;

@Repository
public interface RecommendationRepository extends MongoRepository<Recommendation, String> {

	public List<Recommendation> findByUserId(String userId);

	public Optional<Recommendation> findByActivityId(String activityId);
}
