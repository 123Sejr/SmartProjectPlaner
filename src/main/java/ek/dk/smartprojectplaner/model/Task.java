package ek.dk.smartprojectplaner.model;

import java.time.LocalDate;

public class Task {
    private int id;
    private String name;
    private String desc;
    private LocalDate startDate;
    private LocalDate endDate;

    // Tom constructor til Spring
    public Task() {
    }

    public Task(int id, String name, String desc, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
