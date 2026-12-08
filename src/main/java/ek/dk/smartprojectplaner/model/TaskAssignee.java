package ek.dk.smartprojectplaner.model;

public class TaskAssignee {
    private int personId;
    private int taskId;

    public TaskAssignee() {

    }

    public TaskAssignee(int personId, int taskId) {
        this.personId = personId;
        this.taskId = taskId;
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public String toString() {
        return "TaskAssignee{" +
                "personId=" + personId +
                ", taskId=" + taskId +
                '}';
    }
}
