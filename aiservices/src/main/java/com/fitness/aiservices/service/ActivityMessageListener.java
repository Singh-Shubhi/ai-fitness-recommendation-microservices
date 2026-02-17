package com.fitness.aiservices.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fitness.aiservices.modal.Activity;
import com.fitness.aiservices.modal.Recommendation;
import com.fitness.aiservices.repository.RecommendationRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityMessageListener {

	private final ActivityAiService activityAiService;
	private final RecommendationRepository recommendationRepository;

	@KafkaListener(topics = "${spring.kafka.topic.name}", groupId = "activity-processor-group")
	public void processActivity(Activity activity) {
		log.info("Received Activity for processing: {}", activity.getUserId());
		Recommendation recommendation = activityAiService.generateRecommendation(activity);
		recommendationRepository.save(recommendation);

	}

}
