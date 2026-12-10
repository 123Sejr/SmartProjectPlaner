package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.model.Staff;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.context.jdbc.Sql.ExecutionPhase.BEFORE_TEST_METHOD;

@SpringBootTest
@ActiveProfiles("test")
@Sql(scripts = "classpath:h2init.sql", executionPhase = BEFORE_TEST_METHOD)
public class CalculatorTest {
    @Autowired
    private Calculator calculator;

    @Test
    void shouldCalculateTotalWorkingHoursPerPerson() {
        Staff staff = calculator.getStaffMemberByProject(1, 1);
        double result = calculator.calculateTotalWorkingHoursPerPerson(staff);

        assertEquals(100.0, result);

    }

    @Test
    void shouldCalculateRequiredWorkingHoursPerPerson() {
        Staff staff = calculator.getStaffMemberByProject(1, 1);

        double result = calculator.calculateRequiredWorkingHoursPerPerson(staff);

        assertEquals(40.0, result);
    }

    @Test
    void shouldCalculateRemainingWorkingHours() {
        Staff staff = calculator.getStaffMemberByProject(1, 1);

        double result = calculator.calculateRemainingWorkingHours(staff);

        assertEquals(60.0, result);
    }

    @Test
    void shouldCalculateTotalWorkingHoursPerProject(){
        double result = calculator.calculateTotalWorkingHoursPerProject(1);

        assertEquals(248.0, result);
    }
}
