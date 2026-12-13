package com.hackerearth.fullstack.backend;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hackerearth.fullstack.backend.dto.request.LoginRequest;
import com.hackerearth.fullstack.backend.dto.request.SignupRequest;
import com.hackerearth.fullstack.backend.dto.response.JwtResponse;
import com.hackerearth.fullstack.backend.model.User;
import com.hackerearth.fullstack.backend.repository.UserRepository;
import com.hackerearth.fullstack.backend.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.io.IOException;
import java.util.List;

@SpringBootTest
@AutoConfigureMockMvc()
@ActiveProfiles(value = "test")
public abstract class AbstractTest {

    @Autowired
    protected MockMvc mockMvc;
    @Autowired
    protected ObjectMapper objectMapper;

    @Autowired
    protected UserRepository userRepository;
    @Autowired
    protected UserService userService;

    protected String uri = "/api/v1";

    protected String token;
    protected User testUser;

//    @MockBean
//    protected CalorieLimitRepository calorieLimitRepository;
//    @MockBean
//    protected DietRepository dietRepository;
//    @MockBean
//    protected FoodListItemRepository foodListItemRepository;
//    @MockBean
//    protected FoodRepository foodRepository;


    @BeforeEach
    void setUp() throws Exception {
        if(token != null) return;

        SignupRequest signupRequest = new SignupRequest();
        signupRequest.setEmailId("test-email@gmail.com");
        signupRequest.setUsername("test-user");
        signupRequest.setPassword("password");
        signupRequest.setConfirmPassword("password");

        String signupUri = "/api/auth/signup";
        MvcResult signupResult = mockMvc.perform(MockMvcRequestBuilders.post(signupUri)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(mapToJson(signupRequest))).andReturn();

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUsername("test-user");
        loginRequest.setPassword("password");
        String loginUri = "/api/auth/signin";
        MvcResult signinResult = mockMvc.perform(MockMvcRequestBuilders.post(loginUri)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(mapToJson(loginRequest))).andReturn();
        JwtResponse loginResponse= mapFromJson(signinResult.getResponse().getContentAsString(), JwtResponse.class);
        token=loginResponse.getToken();

        testUser = new User();
        testUser.setUserName(loginResponse.getUsername());
        testUser.setId(loginResponse.getId());
    }

    protected String mapToJson(Object obj) throws JsonProcessingException {
//        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(obj);
    }

    protected <T> T mapFromJson(String json, Class<T> clazz) throws IOException {
//        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(json, clazz);
    }

    public static <E> List<E> mapListFromJSON(final TypeReference<List<E>> type, final String jsonPacket) throws Exception {
        return new ObjectMapper().convertValue(new ObjectMapper().readValue(jsonPacket, type),new TypeReference<List<E>>() { });
    }

    public class Response<A,B>
    {
        A response;
        B responseCode;
        Response(A response,B responseCode)
        {
            this.response=response;
            this.responseCode=responseCode;
        }

        public A getResponse() {
            return response;
        }

        public void setResponse(A response) {
            this.response = response;
        }

        public B getResponseCode() {
            return responseCode;
        }

        public void setResponseCode(B responseCode) {
            this.responseCode = responseCode;
        }
    }

    public class ListResponse<List,B>
    {
        List response;
        B responseCode;
        ListResponse(List response,B responseCode)
        {
            this.response=response;
            this.responseCode=responseCode;
        }

        public List getResponse() {
            return response;
        }

        public void setResponse(List response) {
            this.response = response;
        }

        public B getResponseCode() {
            return responseCode;
        }

        public void setResponseCode(B responseCode) {
            this.responseCode = responseCode;
        }
    }

    public <T,G> Response<T,Integer> performRequest(G request,Class<T> responseClass,String uri)throws Exception
    {
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post(uri)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(mapToJson(request))
                .header("Authorization","Bearer "+token)
        ).andReturn();
        return new Response<>(mapFromJson(result.getResponse().getContentAsString(),responseClass),result.getResponse().getStatus());
    }

    public <T,G> Response<T,Integer> performGetRequest(Class<T> responseClass,String uri)throws Exception
    {
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders
                .get(uri).header("Authorization","Bearer "+token)
        ).andReturn();
        return new Response<>(mapFromJson(result.getResponse().getContentAsString(),responseClass),result.getResponse().getStatus());
    }

    public <E,G> ListResponse<List<E>,Integer> performListRequest(G request,String uri)throws Exception
    {
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post(uri)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(mapToJson(request))
                .header("Authorization","Bearer "+token)
        ).andReturn();
        List<E> properties = mapListFromJSON(new TypeReference<List<E>>() {},result.getResponse().getContentAsString());

        return new ListResponse<>(properties,result.getResponse().getStatus());
    }

    public <E> ListResponse<List<E>,Integer> performGetListRequest(String uri)throws Exception
    {
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get(uri).header("Authorization","Bearer "+token)).andReturn();
        List<E> properties = mapListFromJSON(new TypeReference<List<E>>() {},result.getResponse().getContentAsString());
        return new ListResponse<>(properties,result.getResponse().getStatus());
    }
}
