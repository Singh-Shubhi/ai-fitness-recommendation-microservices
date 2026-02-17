package com.fitness.activityservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.modals.Activity;
import com.fitness.activityservice.repository.ActivityRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ActivityService {

	private final ActivityRepository activityRepository;

	private final UserValidationService userValidationService;
	private final KafkaTemplate<String, Activity> kafkaTemplate;

	@Value("${spring.kafka.topic.name}")
	private String topicName;

	public ActivityResponse trackActivity(ActivityRequest request) {

		boolean isValidUser = userValidationService.validateUser(request.getUserId());

		if (!isValidUser) {
			throw new RuntimeException("Invalid User: " + request.getUserId());
		}

		Activity activity = Activity.builder().userId(request.getUserId()).type(request.getType())
				.duration(request.getDuration()).caloriesBurned(request.getCaloriesBurned())
				.startTime(request.getStartTime()).additionalMetrics(request.getAdditionalMetrics()).build();

		Activity savedActivity = activityRepository.save(activity);
		try {
			kafkaTemplate.send(topicName, savedActivity.getUserId(), savedActivity);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return mapToResponse(savedActivity);
	}

	private ActivityResponse mapToResponse(Activity savedActivity) {
		ActivityResponse response = new ActivityResponse();
		response.setId(savedActivity.getId());
		response.setUserId(savedActivity.getUserId());
		response.setType(savedActivity.getType());
		response.setDuration(savedActivity.getDuration());
		response.setCaloriesBurned(savedActivity.getCaloriesBurned());
		response.setStartTime(savedActivity.getStartTime());
		response.setAdditionalMetrics(savedActivity.getAdditionalMetrics());
		response.setCreatedAt(savedActivity.getCreatedAt());
		response.setUpdatedAt(savedActivity.getUpdatedAt());
		return response;

	}

	public List<ActivityResponse> getUserActivities(String userId) {
		List<Activity> activityList = activityRepository.findByUserId(userId);	
		return activityList.stream().map(this::mapToResponse).collect(Collectors.toList());
	}
}
