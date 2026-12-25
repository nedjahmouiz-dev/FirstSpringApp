package pl.vistula.firstspringapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class FirstSpringAppApplicationTests {
    @Autowired
    MockMvc mvc;

    @Test
    void returnsTextAndRendersGreetings() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk())
            .andExpect(content().string("Hello Vistula, in my first Spring controller."));
        mvc.perform(get("/greeting")).andExpect(content().string(containsString("Hello, World!")));
        mvc.perform(get("/greeting").param("name", "Vistula"))
            .andExpect(content().string(containsString("Hello, Vistula!")));
        mvc.perform(get("/images/vistula.png")).andExpect(status().isOk());
    }
}
