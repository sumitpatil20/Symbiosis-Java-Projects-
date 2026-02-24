package com.sp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "course_info")

public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int course_id;
	@Column(name = "course_name")
	private String course_name;
	private String course_description;
	private int course_duration;
	
	public int getCourse_id() {
		return course_id;
	}
	public void setCourse_id(int course_id) {
		this.course_id = course_id;
	}
	public String getCourse_name() {
		return course_name;
	}
	public void setCourse_name(String course_name) {
		this.course_name = course_name;
	}
	public String getCourse_description() {
		return course_description;
	}
	public void setCourse_description(String course_description) {
		this.course_description = course_description;
	}
	public int getCourse_duration() {
		return course_duration;
	}
	public void setCourse_duration(int course_duration) {
		this.course_duration = course_duration;
	}
	
	public Course() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Course(String course_name, String course_description, int course_duration) {
		super();
		this.course_name = course_name;
		this.course_description = course_description;
		this.course_duration = course_duration;
	}
	
	@Override
	public String toString() {
		return "Course [course_id=" + course_id + ", course_name=" + course_name + ", course_description="
				+ course_description + ", course_duration=" + course_duration + "]";
	}
	
}


