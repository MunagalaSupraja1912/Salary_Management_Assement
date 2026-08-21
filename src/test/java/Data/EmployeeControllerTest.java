package Data;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void shouldReturnEmployeesPage() throws Exception {
        this.mockMvc.perform(get("/api/employees?page=0&size=10"))
                .andExpect(status().isOk());
    }

    @Test
    public void shouldReturnAnalytics() throws Exception {
        this.mockMvc.perform(get("/api/employees/analytics"))
                .andExpect(status().isOk());
    }
}