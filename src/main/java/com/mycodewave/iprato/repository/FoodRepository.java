package com.mycodewave.iprato.repository;

import com.mycodewave.iprato.entity.FoodEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FoodRepository extends MongoRepository<FoodEntity, String> {
}
