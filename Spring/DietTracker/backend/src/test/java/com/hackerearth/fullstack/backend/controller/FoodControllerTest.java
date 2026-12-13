package com.hackerearth.fullstack.backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hackerearth.fullstack.backend.AbstractTest;
import com.hackerearth.fullstack.backend.dto.request.FoodRequest;
import com.hackerearth.fullstack.backend.exception.ErrorDetails;
import com.hackerearth.fullstack.backend.model.Food;
import com.hackerearth.fullstack.backend.repository.FoodRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Arrays;
import java.util.List;

import static com.hackerearth.fullstack.backend.utils.Constants.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

class FoodControllerTest extends AbstractTest {

    @MockBean
    private FoodRepository foodRepository;

    @Test
    void submitFoodItemForRetrieval() throws Exception {
        FoodRequest foodRequest = new FoodRequest();
        foodRequest.setName("pasta");
        foodRequest.setCalories(400);
        ArgumentCaptor<Food> foodArgumentCaptor = ArgumentCaptor.forClass(Food.class);
        when(foodRepository.save(any(Food.class))).then(returnsFirstArg());
        MvcResult mvcResult = mockMvc.perform(post(uri + "/food")
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                    .content(mapToJson(foodRequest))
                        .header("Authorization","Bearer "+token))
                .andReturn();
        Food food = mapFromJson(mvcResult.getResponse().getContentAsString(), Food.class);
        assertThat(food.getCalories()).isEqualTo(400);
        assertThat(food.getName()).isEqualTo("pasta");
        verify(foodRepository).save(foodArgumentCaptor.capture());
        Food capturedFood = foodArgumentCaptor.getValue();
        assertThat(food.getCalories()).isEqualTo(capturedFood.getCalories());
        assertThat(food.getName()).isEqualTo(capturedFood.getName());
    }

    @Test
    void foodNameCannotBeNull() throws Exception {
        FoodRequest foodRequest = new FoodRequest();
        foodRequest.setCalories(255);
        MvcResult mvcResult = mockMvc.perform(post(uri + "/food")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(mapToJson(foodRequest))
                        .header("Authorization","Bearer "+token)
                ).andReturn();
        int status = mvcResult.getResponse().getStatus();
        ErrorDetails errorDetails = mapFromJson(mvcResult.getResponse().getContentAsString(), ErrorDetails.class);
        assertThat(status).isEqualTo(FOOD_NAME_CANNOT_BE_NULL);
        assertThat(errorDetails.getMessage()).isEqualTo(FOOD_NAME_CANNOT_BE_NULL_MESSAGE);
    }

    @Test
    void foodNameCannotBeEmpty() throws Exception {
        FoodRequest foodRequest = new FoodRequest();
        foodRequest.setName("");
        MvcResult mvcResult = mockMvc.perform(post(uri + "/food")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(mapToJson(foodRequest))
                        .header("Authorization","Bearer "+token)
                ).andReturn();
        int status = mvcResult.getResponse().getStatus();
        ErrorDetails errorDetails = mapFromJson(mvcResult.getResponse().getContentAsString(), ErrorDetails.class);
        assertThat(status).isEqualTo(FOOD_NAME_CANNOT_BE_EMPTY);
        assertThat(errorDetails.getMessage()).isEqualTo(FOOD_NAME_CANNOT_BE_EMPTY_MESSAGE);
    }

    @Test
    void foodCaloriesCannotBeZeroOrNegative() throws Exception {
        FoodRequest foodRequest = new FoodRequest();
        foodRequest.setName("salad");
        foodRequest.setCalories(-10);
        MvcResult mvcResult = mockMvc.perform(post(uri + "/food")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(mapToJson(foodRequest))
                        .header("Authorization","Bearer "+token)
                ).andReturn();
        int status = mvcResult.getResponse().getStatus();
        ErrorDetails errorDetails = mapFromJson(mvcResult.getResponse().getContentAsString(), ErrorDetails.class);
        assertThat(status).isEqualTo(FOOD_CALORIES_CANNOT_BE_ZERO_OR_NEGATIVE);
        assertThat(errorDetails.getMessage()).isEqualTo(FOOD_CALORIES_CANNOT_BE_ZERO_OR_NEGATIVE_MESSAGE);
        foodRequest.setCalories(0);
        mvcResult = mockMvc.perform(post(uri + "/food")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(mapToJson(foodRequest))
                        .header("Authorization","Bearer "+token)
                ).andReturn();
        status = mvcResult.getResponse().getStatus();
        errorDetails = mapFromJson(mvcResult.getResponse().getContentAsString(), ErrorDetails.class);
        assertThat(status).isEqualTo(FOOD_CALORIES_CANNOT_BE_ZERO_OR_NEGATIVE);
        assertThat(errorDetails.getMessage()).isEqualTo(FOOD_CALORIES_CANNOT_BE_ZERO_OR_NEGATIVE_MESSAGE);
    }

    @Test
    void getAllFoodItems() throws Exception {
        when(foodRepository.findAll())
                .thenReturn(Arrays.asList(new Food("juice",150), new Food("egg", 200)));
        ListResponse<List<Food>, Integer> listResponse= performGetListRequest(uri + "/food");
        System.out.println(listResponse.getResponse());
        Food foodItem1 = new ObjectMapper().convertValue(listResponse.getResponse().get(0), Food.class);
        assertThat(foodItem1.getName()).isEqualTo("juice");
        assertThat(foodItem1.getCalories()).isEqualTo(150);
        Food foodItem2 = new ObjectMapper().convertValue(listResponse.getResponse().get(1), Food.class);
        assertThat(foodItem2.getName()).isEqualTo("egg");
        assertThat(foodItem2.getCalories()).isEqualTo(200);
    }
}