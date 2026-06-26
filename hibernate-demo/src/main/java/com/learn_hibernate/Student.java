package com.learn_hibernate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity(name="Student_data") // to change table name
// @Table(name="Student_data")    // to change table name without changing entity name
// from class name we get entity name and from entity name we get table name
public class Student {
    @Id
    @Column(name="studnent_id") // to change column name
    private int id;
    @Column(name="student_name")
    private String name;
    private String tech;

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getTech(){
        return tech;
    }
    public void setTech(String tech){
        this.tech = tech;
    }
    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", tech=" + tech + "]";
    }
}
