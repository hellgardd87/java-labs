package com.danil.labs.controller;

import com.danil.labs.entity.DepartmentEntity;
import com.danil.labs.service.DepartmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import javax.sql.DataSource;
import java.util.List;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class DepartmentControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private DepartmentService service;
    @MockitoBean
    private DataSource dataSource;

    @Test
    void findByIdReturnsDepartment() throws Exception {
        DepartmentEntity department = new DepartmentEntity(1, "name", true);
        when(service.findById(1)).thenReturn(department);
        mockMvc.perform(get("/departments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("name"))
                .andExpect(jsonPath("$.budget").value(true));
        verify(service).findById(1);
    }

    @Test
    void saveReturnsCreatedId() throws Exception {
        when(service.save("Отдел разработки", true)).thenReturn(1);

        mockMvc.perform(post("/departments")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "name": "Отдел разработки",
                            "budget": true
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(1));
        verify(service).save("Отдел разработки", true);
    }

    @Test
    void findAllReturnsDepartments() throws Exception {
        List<DepartmentEntity> departments = List.of(
                new DepartmentEntity(1, "Отдел разработки", true),
                new DepartmentEntity(2, "Отдел сопровождения", false)
        );
        when(service.findAll()).thenReturn(departments);

        mockMvc.perform(get("/departments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Отдел разработки"))
                .andExpect(jsonPath("$[0].budget").value(true))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("Отдел сопровождения"))
                .andExpect(jsonPath("$[1].budget").value(false));
        verify(service).findAll();
    }

    @Test
    void findAllReturnsEmptyArray() throws Exception {
        when(service.findAll()).thenReturn(List.of());
        mockMvc.perform(get("/departments"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
        verify(service).findAll();
    }

    @Test
    void findByNameReturnsDepartment() throws Exception {
        DepartmentEntity department = new DepartmentEntity(1, "Отдел разработки", true);

        when(service.findByName("Отдел разработки")).thenReturn(department);
        mockMvc.perform(get("/departments/search")
                        .param("name", "Отдел разработки"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Отдел разработки"))
                .andExpect(jsonPath("$.budget").value(true));
        verify(service).findByName("Отдел разработки");
    }

    @Test
    void updatePassesDepartmentToService() throws Exception {
        mockMvc.perform(put("/departments/update")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "id": 1,
                            "name": "Отдел сопровождения",
                            "budget": false
                        }
                        """))
                .andExpect(status().isOk());
        verify(service).update(argThat(entity ->
                entity != null
                && Integer.valueOf(1).equals(entity.getId())
                && "Отдел сопровождения".equals(entity.getName())
                && Boolean.FALSE.equals(entity.isBudget())
        ));
    }

    @Test
    void deleteByIdCallsService() throws Exception {
        mockMvc.perform(delete("/departments/1"))
                .andExpect(status().isOk());
        verify(service).deleteById(1);
    }

}
