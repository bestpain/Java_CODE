package com.hackerearth.fullstack.backend.controller;

import com.hackerearth.fullstack.backend.AbstractTest;
import com.hackerearth.fullstack.backend.dto.request.DietRequest;
import com.hackerearth.fullstack.backend.dto.response.DietCalculateResponse;
import com.hackerearth.fullstack.backend.dto.response.MessageResponse;
import com.hackerearth.fullstack.backend.exception.ErrorDetails;
import com.hackerearth.fullstack.backend.model.Diet;
import com.hackerearth.fullstack.backend.model.Food;
import com.hackerearth.fullstack.backend.model.FoodListItem;
import com.hackerearth.fullstack.backend.repository.DietRepository;
import com.hackerearth.fullstack.backend.repository.FoodListItemRepository;
import com.hackerearth.fullstack.backend.repository.FoodRepository;
import com.hackerearth.fullstack.backend.utils.Constants;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class DietControllerTest extends AbstractTest {

    @Autowired
    private DietRepository dietRepository;
    @Autowired
    private FoodRepository foodRepository;
    @Autowired
    private FoodListItemRepository foodListItemRepository;

    private String endpoint = super.uri + "/diet";

    @BeforeAll
    static void beforeAll(@Autowired FoodRepository foodRepository) {
        foodRepository.deleteAll();
        foodRepository.save(new Food("salad", 110));
        foodRepository.save(new Food("fish", 200));
        foodRepository.save(new Food("orange", 40));
//        for(Food f: foodRepository.findAll()) {
//            System.out.println(f.getId() +"  "+f.getName());
//        }
    }

    @Test
    void createNewDietForGivenDate() throws Exception {
        List<Food> list = foodRepository.findAll();
        DietRequest dietRequest = new DietRequest();
        dietRequest.setDate(LocalDate.parse("2022-03-04"));
        dietRequest.setList(Arrays.asList(
                new FoodListItem(list.get(0), 4),
                new FoodListItem(list.get(1), 6),
                new FoodListItem(list.get(2), 3)
        ));

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.post(endpoint)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(mapToJson(dietRequest))
                .header("Authorization","Bearer "+token)
        ).andReturn();
        int status = mvcResult.getResponse().getStatus();
        MessageResponse messageResponse = mapFromJson(mvcResult.getResponse().getContentAsString(), MessageResponse.class);

        assertThat(status).isEqualTo(201);
        assertThat(messageResponse.getMessage()).isEqualTo(Constants.DIET_CREATED);
        Diet diet = dietRepository.findDietByLocalDateAndUser_Id(LocalDate.parse("2022-03-04"), testUser.getId());
        for(int i = 0; i < diet.getList().size(); i++) {
            assertThat(diet.getList().get(i).getFood().getName()).isEqualTo(dietRequest.getList().get(i).getFood().getName());
            assertThat(diet.getList().get(i).getQuantity()).isEqualTo(dietRequest.getList().get(i).getQuantity());
        }
    }

    @Test
    void modifyExistingDietForGivenDate() throws Exception {
        List<Food> list = foodRepository.findAll();
        DietRequest dietRequest = new DietRequest();
        dietRequest.setDate(LocalDate.parse("2021-09-11"));
        dietRequest.setList(Arrays.asList(
                new FoodListItem(list.get(0), 2),
                new FoodListItem(list.get(1), 7),
                new FoodListItem(list.get(2), 5)
        ));
        foodListItemRepository.saveAll(dietRequest.getList());
        long existingId = dietRepository.save(new Diet(testUser, dietRequest.getDate(), null, dietRequest.getList())).getId();
        dietRequest.setList(Arrays.asList(
                new FoodListItem(list.get(0), 4),
                new FoodListItem(list.get(1), 1)
        ));

        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.post(endpoint)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(mapToJson(dietRequest))
                .header("Authorization","Bearer "+token)
        ).andReturn();
        int status = mvcResult.getResponse().getStatus();
        MessageResponse messageResponse = mapFromJson(mvcResult.getResponse().getContentAsString(), MessageResponse.class);

        assertThat(status).isEqualTo(302);
        assertThat(messageResponse.getMessage()).isEqualTo(Constants.DIET_FOUND_AND_MODIFIED);
        Diet diet = dietRepository.findDietByLocalDateAndUser_Id(LocalDate.parse("2021-09-11"), testUser.getId());
        for(int i = 0; i < diet.getList().size(); i++) {
            assertThat(diet.getList().get(i).getFood().getName()).isEqualTo(dietRequest.getList().get(i).getFood().getName());
            assertThat(diet.getList().get(i).getQuantity()).isEqualTo(dietRequest.getList().get(i).getQuantity());
        }
        assertThat(dietRepository.findDietByLocalDateAndUser_Id(LocalDate.parse("2021-09-11"),testUser.getId()).getId()).isEqualTo(existingId);
    }

    @Test
    void foodListCannotBeNull() throws Exception {
        DietRequest dietRequest = new DietRequest();
        dietRequest.setDate(LocalDate.parse("2022-11-12"));
        Response<ErrorDetails, Integer> response = performRequest(dietRequest, ErrorDetails.class, endpoint);
        int status = response.getResponseCode();
        ErrorDetails errorDetails = response.getResponse();
        assertThat(status).isEqualTo(407);
        assertThat(errorDetails.getMessage()).isEqualTo(Constants.FOOD_LIST_CANNOT_BE_NULL_MESSAGE);
    }

    @Test
    void dietDateCannotBeNull() throws Exception {
        DietRequest dietRequest = new DietRequest();
        dietRequest.setList(new ArrayList<>());
        Response<ErrorDetails, Integer> response = performRequest(dietRequest, ErrorDetails.class, endpoint);
        int status = response.getResponseCode();
        ErrorDetails errorDetails = response.getResponse();
        assertThat(status).isEqualTo(406);
        assertThat(errorDetails.getMessage()).isEqualTo(Constants.DATE_CANNOT_BE_NULL_MESSAGE);
    }

    @Test
    void getDietForGivenDate() throws Exception {
        List<Food> list = foodRepository.findAll();
        DietRequest dietRequest = new DietRequest();
        dietRequest.setDate(LocalDate.parse("2022-12-08"));
        dietRequest.setList(Arrays.asList(
                new FoodListItem(list.get(0), 2)
        ));
        foodListItemRepository.saveAll(dietRequest.getList());
        dietRepository.save(new Diet(testUser, dietRequest.getDate(), null, dietRequest.getList())).getId();

        Response<Diet, Integer> response = performGetRequest(Diet.class, endpoint + "?date=2022-12-08");
        int status = response.getResponseCode();
        Diet diet = response.getResponse();

        assertThat(status).isEqualTo(302);
        assertThat(diet.getLocalDate()).isEqualTo(LocalDate.parse("2022-12-08"));
        assertThat(diet.getList().get(0).getFood().getName()).isEqualTo(dietRequest.getList().get(0).getFood().getName());
        assertThat(diet.getList().get(0).getFood().getCalories()).isEqualTo(dietRequest.getList().get(0).getFood().getCalories());
        assertThat(diet.getList().get(0).getQuantity()).isEqualTo(dietRequest.getList().get(0).getQuantity());
    }

    @Test
    void cannotGetDietThatIsNotStored() throws Exception {
        Response<ErrorDetails, Integer> response = performGetRequest(ErrorDetails.class, endpoint + "?date=2001-09-08");
        int status = response.getResponseCode();
        ErrorDetails errorDetails = response.getResponse();
        assertThat(status).isEqualTo(408);
        assertThat(errorDetails.getMessage()).isEqualTo(Constants.DIET_WAS_NOT_FOUND_MESSAGE);
    }


    @Test
    void getCurrentTotalCaloriesForGivenDate() throws Exception {
        List<Food> list = foodRepository.findAll();
        DietRequest dietRequest = new DietRequest();
        dietRequest.setDate(LocalDate.parse("2021-07-11"));
        dietRequest.setList(Arrays.asList(
                new FoodListItem(list.get(0), 2),
                new FoodListItem(list.get(1), 3),
                new FoodListItem(list.get(2), 4)
        ));
        foodListItemRepository.saveAll(dietRequest.getList());
        dietRepository.save(new Diet(testUser, dietRequest.getDate(), null, dietRequest.getList())).getId();
        Response<DietCalculateResponse, Integer> response = performGetRequest(DietCalculateResponse.class, endpoint + "/calculate?date=2021-07-11");
        int status = response.getResponseCode();
        DietCalculateResponse calculateResponse = response.getResponse();
        assertThat(status).isEqualTo(302);
        assertThat(calculateResponse.getTotal()).isEqualTo(980);
    }

    @Test
    void cannotCalculateTotalCaloriesForUnknownDate() throws Exception {
        Response<ErrorDetails, Integer> response = performGetRequest(ErrorDetails.class, endpoint + "/calculate?date=2022-10-21");
        int status = response.getResponseCode();
        ErrorDetails errorDetails = response.getResponse();
        assertThat(status).isEqualTo(408);
        assertThat(errorDetails.getMessage()).isEqualTo(Constants.DIET_WAS_NOT_FOUND_MESSAGE);
    }
}