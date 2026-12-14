package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;

import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(ProjectController.class)
class ProjectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    //Stand-in for vores service-lag
    @MockitoBean
    private ProjectService projectService;

    @MockitoBean
    private AppUserService appUserService;

    @MockitoBean
    private SubProjectService subProjectService;

    @MockitoBean
    private TaskService taskService;

    @MockitoBean
    private Calculator calculator;


    //Tester om GET request til endpointet /{id}/project-dashboard returnerer en 200 OK status
    // og view'er html siden med navnet "project-dashboard".
    @Test
    void shouldShowProjectDashboard() throws Exception {
        Project project = new Project (1, "Reklame", "Dette er en detaljeret beskrivelse af projektet.", LocalDate.of(2027,1,20), LocalDate.of(2027,6,1), 10F, 2);
        when(projectService.getProjectById(project.getId())).thenReturn(project);

        mockMvc.perform(get("/1/project-dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("project-dashboard"))
                .andExpect(model().attributeExists("project"))
                .andExpect(model().attributeExists("subprojects"))
                .andExpect(model().attributeExists("tasks"))
                .andExpect(model().attributeExists("totalWorkHours"))
                .andExpect(model().attributeExists("staffData"));
    }

    //Tester om GET request til index endpointet returnerer en 200 OK status
    // og view'er html siden med navnet "show-all-projects".
    @Test
    void shouldGetAllProjects() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("show-all-projects"));
    }


    //Tester om POST requesten til endpointet "/{id}/delete-project" returnerer en 200 OK status
    // og view'er html siden med navnet "delete-project-success"
    @Test
    void shouldDeleteProject() throws Exception {
        Project project = new Project (1, "Reklame", "Dette er en detaljeret beskrivelse af projektet.", LocalDate.of(2027,1,20), LocalDate.of(2027,6,1), 10F, 2);
        when(projectService.getProjectById(project.getId())).thenReturn(project);

        projectService.deleteProject(project.getId());

        mockMvc.perform(post("/1/delete-project"))
                .andExpect(status().isOk())
                .andExpect(view().name("delete-project-success"));

    }


}