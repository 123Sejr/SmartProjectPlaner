package ek.dk.smartprojectplaner.model;


import java.time.LocalDate;

public class Project {
    private int id;
    private String name;
    private String desc;
    private LocalDate startDate;
    private LocalDate endDate;
    private Float rawMaterial = 0f; //Definerer rawMaterial til 0 hvis intet rawMaterial er givet. Brugt til at oprette et projekt med 0 rawMaterial timer.
    private int postProducerId;

    public Project() {

    }


    public Project(int id, String name, String desc, LocalDate startDate, LocalDate endDate, Float rawMaterial, int postProducerId) {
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

    public Float getRawMaterial(){
        return this.rawMaterial;
    }

    public void setRawMaterial(Float rawMaterial){
        this.rawMaterial = rawMaterial;
    }

    public int getPostProducerId() {
        return postProducerId;
    }

    public void setPostProducerId(int postProducerId) {
        this.postProducerId = postProducerId;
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
