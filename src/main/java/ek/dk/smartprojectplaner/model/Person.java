package ek.dk.smartprojectplaner.model;


public class Person {
    private int id;
    private String name;
    private String role;
    private double weeksHired;
    private double workHours;



    public Person(int id, String name, String role, double weeksHired, double workHours) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.weeksHired = weeksHired;
        this.workHours = workHours;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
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



    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
