package de.neuefische.java.springmultiplerestclienttests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.restclient.test.MockServerRestClientCustomizer;
import org.springframework.boot.restclient.test.autoconfigure.AutoConfigureMockRestServiceServer;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.web.client.RestClient;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@SpringBootTest
@AutoConfigureMockMvc
class ControllerBTest {

    @TestConfiguration
    static class MockConfig {
        @Bean
        public MockServerRestClientCustomizer mockServerRestClientCustomizer() {
            return new MockServerRestClientCustomizer();
        }
    }

    @Autowired
    MockMvc mockMvc;

    @Autowired
    MockServerRestClientCustomizer customizer;

    @Autowired
    RestClient.Builder builder;

    MockRestServiceServer mockServer;

    @BeforeEach
    void setUp() {
        mockServer = customizer.getServer(builder);
        System.out.println(mockServer);
    }

    @Test
    void getA() throws Exception {

        mockServer.expect(requestTo("https://jsonplaceholder.typicode.com/posts/2"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess("API-B", MediaType.TEXT_HTML));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/b"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("API-B"));
    }
}
