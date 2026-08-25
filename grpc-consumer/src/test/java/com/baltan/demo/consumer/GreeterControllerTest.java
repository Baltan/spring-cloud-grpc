package com.baltan.demo.consumer;

import com.baltan.demo.grpc.HelloReply;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GreeterController.class)
class GreeterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private GreeterClient greeterClient;

    @Test
    void shouldReturnGrpcResponseAsJson() throws Exception {
        when(greeterClient.sayHello("Baltan")).thenReturn(HelloReply.newBuilder()
                .setMessage("Hello, Baltan!")
                .setServedBy("grpc-provider")
                .build());

        mockMvc.perform(get("/api/hello").param("name", "Baltan"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello, Baltan!"))
                .andExpect(jsonPath("$.servedBy").value("grpc-provider"));
    }
}
