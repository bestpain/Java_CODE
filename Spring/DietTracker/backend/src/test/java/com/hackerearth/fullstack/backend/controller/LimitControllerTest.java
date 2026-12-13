package com.hackerearth.fullstack.backend.controller;

import com.hackerearth.fullstack.backend.AbstractTest;
import com.hackerearth.fullstack.backend.dto.request.CalorieLimitRequest;
import com.hackerearth.fullstack.backend.exception.ErrorDetails;
import com.hackerearth.fullstack.backend.model.CalorieLimit;
import com.hackerearth.fullstack.backend.repository.CalorieLimitRepository;
import com.hackerearth.fullstack.backend.utils.Constants;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LimitControllerTest extends AbstractTest {

    @Autowired
    private CalorieLimitRepository calorieLimitRepository;

    private String endpoint = super.uri + "/limit";

    @Test
    void submitNewCalorieLimit() throws Exception {
        CalorieLimitRequest limitRequest = new CalorieLimitRequest();
        limitRequest.setDate(LocalDate.parse("2022-01-05"));
        limitRequest.setLimit(1500);

        Response<CalorieLimit, Integer> response = performRequest(limitRequest, CalorieLimit.class, endpoint);
        int status = response.getResponseCode();
        CalorieLimit calorieLimit = response.getResponse();

        assertThat(status).isEqualTo(201);
        assertThat(calorieLimit.getCalorieLimit()).isEqualTo(1500);
        assertThat(calorieLimit.getLocalDate()).isEqualTo(LocalDate.parse("2022-01-05"));
        assertThat(calorieLimitRepository.getOne(calorieLimit.getId())).isNotNull();
    }

    @Test
    void modifyExistingCalorieLimit() throws Exception {
        CalorieLimitRequest limitRequest = new CalorieLimitRequest();
        limitRequest.setDate(LocalDate.parse("2022-02-25"));
        limitRequest.setLimit(1820);
        CalorieLimit existingLimit = calorieLimitRepository.save(
                new CalorieLimit(1400,limitRequest.getDate(), testUser));

        Response<CalorieLimit, Integer> response = performRequest(limitRequest, CalorieLimit.class, endpoint);
        int status = response.getResponseCode();
        CalorieLimit calorieLimit = response.getResponse();

        assertThat(status).isEqualTo(200);
        assertThat(calorieLimit.getCalorieLimit()).isEqualTo(1820);
        assertThat(calorieLimit.getLocalDate()).isEqualTo(LocalDate.parse("2022-02-25"));
        assertThat(calorieLimitRepository
                .findCalorieLimitByLocalDateAndUser_Id(limitRequest.getDate(), testUser.getId())
                .getId())
                .isEqualTo(existingLimit.getId());
    }

    @Test
    void dateForCalorieLimitCannotBeNull() throws Exception {
        CalorieLimitRequest limitRequest = new CalorieLimitRequest();
        limitRequest.setLimit(1000);

        Response<ErrorDetails, Integer> response = performRequest(limitRequest, ErrorDetails.class, endpoint);
        int status = response.getResponseCode();
        ErrorDetails errorDetails = response.getResponse();

        assertThat(status).isEqualTo(406);
        assertThat(errorDetails.getMessage()).isEqualTo(Constants.DATE_CANNOT_BE_NULL_MESSAGE);
    }

    @Test
    void dayCalorieLimitCannotBeZeroOrNegative() throws Exception {
        CalorieLimitRequest limitRequest = new CalorieLimitRequest();
        limitRequest.setLimit(0);

        Response<ErrorDetails, Integer> response = performRequest(limitRequest, ErrorDetails.class, endpoint);
        int status = response.getResponseCode();
        ErrorDetails errorDetails = response.getResponse();

        assertThat(status).isEqualTo(405);
        assertThat(errorDetails.getMessage()).isEqualTo(Constants.CALORIE_LIMIT_CANNOT_BE_ZERO_OR_NEGATIVE_MESSAGE);

        limitRequest.setLimit(-100);
        response = performRequest(limitRequest, ErrorDetails.class, endpoint);
        status = response.getResponseCode();
        errorDetails = response.getResponse();

        assertThat(status).isEqualTo(405);
        assertThat(errorDetails.getMessage()).isEqualTo(Constants.CALORIE_LIMIT_CANNOT_BE_ZERO_OR_NEGATIVE_MESSAGE);
    }

    @Test
    void getCalorieLimitForGivenDate() throws Exception{
        CalorieLimit savedLimit = calorieLimitRepository.save(new CalorieLimit(450, LocalDate.parse("2022-01-17"), testUser));
        Response<CalorieLimit, Integer> response = performGetRequest(CalorieLimit.class, endpoint + "?date=2022-01-17");
        int status = response.getResponseCode();
        CalorieLimit calorieLimit = response.getResponse();
        assertThat(status).isEqualTo(302);
        assertThat(calorieLimit.getLocalDate()).isEqualTo(LocalDate.parse("2022-01-17"));
    }

    @Test
    void cannotGetCalorieLimitThatIsNotStored() throws Exception{
        Response<ErrorDetails, Integer> response = performGetRequest(ErrorDetails.class, endpoint + "?date=2021-07-27");
        int status = response.getResponseCode();
        ErrorDetails errorDetails = response.getResponse();
        assertThat(status).isEqualTo(409);
        assertThat(errorDetails.getMessage()).isEqualTo(Constants.DAY_CALORIE_LIMIT_WAS_NOT_FOUND_MESSAGE);
    }
}