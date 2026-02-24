package com.rk.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="course_data")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cid;

    private String courseName;
    private float courseFee;

    public int getCid() {
        return cid;
    }
    public void setCid(int cid) {
        this.cid = cid;
    }
    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public float getCourseFee() {
        return courseFee;
    }
    public void setCourseFee(float courseFee) {
        this.courseFee = courseFee;
    }
    @Override
    public String toString() {
        return "Course [cid=" + cid + ", courseName=" + courseName + ", courseFee=" + courseFee + "]";
    }
}
