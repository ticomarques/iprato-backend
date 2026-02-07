package com.mycodewave.iprato.service;

import com.mycodewave.iprato.io.FoodRequest;
import com.mycodewave.iprato.io.FoodResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FoodService {

    String uploadFile(MultipartFile file);

    FoodResponse addFood(FoodRequest request, MultipartFile file);

    List<FoodResponse> readFoods();

    FoodResponse readFood(String id);

    Boolean deleteFile(String filename);

    void deleteFood(String id);
}
