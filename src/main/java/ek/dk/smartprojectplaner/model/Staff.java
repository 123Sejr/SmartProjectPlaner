package ek.dk.smartprojectplaner.model;

public class Staff {
    private int person_id;
    private int project_id;
    private String name;
    private double weeksHired;
    private double workHours;
    private String role;

    public Staff() {

    }

    public Staff(int person_id, int project_id, String name, double weeksHired, double workHours, String role) {
        this.person_id = person_id;
        this.project_id = project_id;
        this.name = name;
        this.weeksHired = weeksHired;
        this.workHours = workHours;
        this.role = role;
    }

    public int getPerson_id() {
        return person_id;
    }

    public void setPerson_id(int person_id) {
        this.person_id = person_id;
    }

    public int getProject_id() {
        return project_id;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWeeksHired() {
        return weeksHired;
    }

    public void setWeeksHired(double weeksHired) {
        this.weeksHired = weeksHired;
    }

    public double getWorkHours() {
        return workHours;
    }

    public void setWorkHours(double workHours) {
        this.workHours = workHours;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

//    Skal vi bruge denne eller den i calculator?
//    public double getTotalWorkHours() {
//        return workHours * weeksHired;
//    }

    @Override
    public String toString() {
        return "Staff{" +
                "person_id=" + person_id +
                ", project_id=" + project_id +
                ", weeksHired=" + weeksHired +
                ", workHours=" + workHours +
                ", role='" + role + '\'' +
                '}';
    }
}
