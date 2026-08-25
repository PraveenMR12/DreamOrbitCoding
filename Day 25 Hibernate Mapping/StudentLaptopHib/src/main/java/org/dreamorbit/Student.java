package org.dreamorbit;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Student {
    @Id
    private int sId;
    private String sName;
    private int marks;
    @ManyToMany(mappedBy = "student", fetch = FetchType.EAGER)
    private List<Laptop> laptops = new ArrayList<>();

    public int getsId() {
        return sId;
    }

    public void setsId(int sId) {
        this.sId = sId;
    }

    public String getsName() {
        return sName;
    }

    public void setsName(String sName) {
        this.sName = sName;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    //    public List<Laptop> getLaptops() {
//        return laptops;
//    }
//
//    public void setLaptops(List<Laptop> laptops) {
//        this.laptops = laptops;
//    }


    @Override
    public String toString() {
        return "Student{" +
                "sId=" + sId +
                ", sName='" + sName + '\'' +
                ", marks=" + marks +
//                ", laptops=" + laptops +
                '}';
    }
}
