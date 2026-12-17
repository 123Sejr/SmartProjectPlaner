package ek.dk.smartprojectplaner.controller;
import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.service.*;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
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

    // Tester GET-endpoint for create-task formen
    @Test
    void shouldShowCreateTask() throws Exception {
        mockMvc.perform(get("/1/create-task"))
                .andExpect(status().isOk())
                .andExpect(view().name("create-task"));
    }

    // Tester POST-endpointet for når en task gemmes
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

        ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
        verify(taskService).createTask(captor.capture(), eq(1));

        Task captured = captor.getValue();
        assertEquals(1, captured.getId());
        assertEquals("opgave", captured.getName());
        assertEquals("beskrivelse", captured.getDescription());
        assertEquals(LocalDate.of(2025, 11, 10), captured.getStartDate());
        assertEquals(LocalDate.of(2026, 10, 20), captured.getEndDate());
        assertEquals(1, captured.getId());
    }

    // Tester GET-endpointet for add staff formen og hvorvidt de relevante attributes tilføjes
    @Test
    void shouldShowAddStaffToTaskAssignee() throws Exception {
        Task task = new Task(1, "task", "dette er en task",
                LocalDate.of(2026, 10, 28),
                LocalDate.of(2026, 12, 22), 2);
        SubProject subProject = new SubProject(1, "delprojekt", "beskrivelse",
                LocalDate.of(2026, 2, 3),
                LocalDate.of(2026, 12, 31), 1);
        when(taskService.getProjectIdByTaskId(task.getId())).thenReturn(subProject.getProjectId());

        List<Staff> staffList = new ArrayList<>(List.of(
                new Staff(1, 1, "Alice", 8, 37, "Klipper"),
                new Staff(2, 1, "Bob", 8, 37, "Klippeassistent")
        ));
        when(taskService.getStaffFromProject(subProject.getProjectId())).thenReturn(staffList);

        mockMvc.perform(get("/1/add-staff-to-task-assignee"))
                .andExpect(status().isOk())
                .andExpect(view().name("add-staff-to-task-assignee"))
                .andExpect(model().attributeExists("projectId"))
                .andExpect(model().attributeExists("staff"));
    }
}