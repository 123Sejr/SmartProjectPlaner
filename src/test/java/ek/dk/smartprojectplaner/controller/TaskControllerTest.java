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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(ProjectController.class)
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
//        SubProject subProject = new SubProject(
//                1, "Delprojekt", "Beskrivelse",
//                LocalDate.of(2025, 11, 10),
//                LocalDate.of(2026, 10, 20), 1);
//        model.addAttribute("subProjectId", subProject.getId());

        mockMvc.perform(get("/1/create-task"))
                .andExpect(status().isOk())
                .andExpect(view().name("create-task"));
    }

    @Test
    void shouldShowSaveTask() {
        Task task = new Task(1, "opgave", "beskrivelse",
                LocalDate.of(2025, 11, 10),
                LocalDate.of(2026, 10, 20), 1);

//        when(taskService.createTask(task, task.getSubProjectId())).thenReturn(task);

    }
}