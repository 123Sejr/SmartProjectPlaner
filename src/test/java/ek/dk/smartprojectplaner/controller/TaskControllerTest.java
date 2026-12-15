package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    //Stand-in for vores service-lag
    @MockitoBean
    private SubProjectService subProjectService;

    @MockitoBean
    private TaskService taskService;

    @MockitoBean
    private SubTaskService subTaskService;

    @Test
    void shouldShowCreateTask() throws Exception {
        mockMvc.perform(get("/1/create-task"))
                .andExpect(status().isOk())
                .andExpect(view().name("create-task"));
    }

    @Test
    void shouldShowSaveTask() throws Exception {
        mockMvc.perform(post("/1/save-task")
                        .param("id", "1")
                        .param("name", "opgave")
                        .param("description", "beskrivelse")
                        .param("startDate", "2025-11-10")
                        .param("endDate", "2026-10-20")
                        .param("subProjectId", "1"))
                .andExpect(status().isOk());
    }
}