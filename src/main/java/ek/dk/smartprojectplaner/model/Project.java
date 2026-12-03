package ek.dk.smartprojectplaner.model;


import java.time.LocalDate;

public class Project {
    private int id;
    private String name;
    private String desc;
    private LocalDate startDate;
    private LocalDate endDate;
    private float rawMaterial;
    private int postProducerId;

    public Project() {

    }


    public Project(int id, String name, String desc, LocalDate startDate, LocalDate endDate, float rawMaterial, int postProducerId) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rawMaterial = rawMaterial;
        this.postProducerId = postProducerId;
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

    public float getRawMaterial(){
        return this.rawMaterial;
    }

    public void setRawMaterial(float rawMaterial){
        this.rawMaterial = rawMaterial;
    }

    public int getPostProducerId() {
        return postProducerId;
    }

    public void setPostProducerId(int postProducerId) {
        this.postProducerId = postProducerId;
    }

    public float getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(float rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    @Override
    public String toString() {
        return "Project{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", desc='" + desc + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", postProducerId=" + postProducerId +
                ", rawMaterial=" + rawMaterial +
                '}';
    }
}
