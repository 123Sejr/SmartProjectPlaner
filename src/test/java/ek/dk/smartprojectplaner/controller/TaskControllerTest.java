package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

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
    void createTask() {
    }

    @Test
    void saveTask() {
    }

    @Test
    void addStaffToTaskAssignee() {
    }

    @Test
    void saveStaffToTaskAssignee() {
    }

    @Test
    void updateTaskAssignee() {
    }


    }
}