package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.service.SubProjectService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SubProjectController.class)
class SubProjectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    //Stand-in for vores service-lag
    @MockitoBean
    private SubProjectService service;

    //Tester om GET request til endpointet "/subProject/{subProjectId}" returnerer en 200 OK status
    // og view'er html siden med navnet "show-subProject".
    @Test
    void shouldShowSubproject() throws Exception {
        SubProject subProject = new SubProject(1, "Optagelser", "Dette er en beskrivelse af optagelses perioden", LocalDate.of(2027,1,20), LocalDate.of(2027,6,1), 1);
        when(service.findSubprojectById(subProject.getId())).thenReturn(subProject);

        mockMvc.perform(get("/subProject/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("show-subProject"))
                .andExpect(model().attributeExists("subProject"));
    }

    //Tester om GET request til endpointet "/{projectId}/create-subproject" returnerer en 200 OK status
    // og view'er html siden med navnet "create-subproject-form".
    @Test
    void shouldCreateSubproject() throws Exception {
        mockMvc.perform(get("/1/create-subproject"))
                .andExpect(status().isOk())
                .andExpect(view().name("create-subproject-form"));
    }

    //Testes om POST requesten til endpointet "/{projectId}/save-subproject" returnerer en
    // 200 OK status og view'er navnet på html siden "save-subproject".
    //Der vil blive simuler en POST request til endpointet med de nødvendige parametre og derefter tjekkes om
    // service laget bliver kaldt med de forventede parameter.
    @Test
    void shouldSaveNewSubproject() throws Exception {
        mockMvc.perform(post("/1/save-subproject")
                .param("id", "1")
                .param("name", "Klip")
                .param("description", "Dette er en beskrivelse af klippe perioden")
                .param("startDate", "2027-01-20")
                .param("endDate", "2027-06-01")
                .param("projectId", "1"))
                .andExpect(status().isOk())
                .andExpect(view().name("save-subproject"));

        ArgumentCaptor<SubProject> captor = ArgumentCaptor.forClass(SubProject.class);
        verify(service).createSubProject(captor.capture(), eq(1));

        SubProject captured = captor.getValue();
        assertEquals(1, captured.getId());
        assertEquals("Klip", captured.getName());
        assertEquals("Dette er en beskrivelse af klippe perioden", captured.getDescription());
        assertEquals(LocalDate.of(2027,1,20), captured.getStartDate());
        assertEquals(LocalDate.of(2027,6,1), captured.getEndDate());
        assertEquals(1, captured.getProjectId());

    }

    //Tester om POST requesten til endpointet "/delete-subproject/{subprojectId}" returnerer en 200 OK status
    // og view'er html siden med navnet "delete-subproject".
    @Test
    void shouldDeleteSubproject() throws Exception {
        SubProject subProject = new SubProject(1, "Optagelser", "Dette er en beskrivelse af optagelses perioden", LocalDate.of(2027,1,20), LocalDate.of(2027,6,1), 1);
        when(service.findSubprojectById(subProject.getId())).thenReturn(subProject);

        service.deleteSubproject(subProject.getId());

        mockMvc.perform(post("/delete-subproject/1"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("subProject"))
                .andExpect(view().name("delete-subproject"));
    }

}