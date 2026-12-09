package ek.dk.smartprojectplaner.model;

import java.time.LocalDate;

public class SubTask {
    private int id;
    private String name;
    private String description;
    private int taskId;

    //Tom konstruktør til Spring
    public SubTask() {

    }

    public SubTask(int id, String name, String description, int taskId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.taskId = taskId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public String toString() {
        return "SubTask{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", taskId=" + taskId +
                '}';
    }
}
