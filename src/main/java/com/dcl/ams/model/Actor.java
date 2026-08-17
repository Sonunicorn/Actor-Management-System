package com.dcl.ams.model;

import jakarta.persistence.*;


@Entity
@Table(name="actors")
public class Actor {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="actor_name",nullable=false)
	private String name;
	@Column(name="actor_age",nullable=false)
	private int age;
	@Column(name="industry",nullable=false)
	private String industry;
	@Column(name="nationality",nullable=false)
	private String nationality;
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
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getIndustry() {
		return industry;
	}
	public void setIndustry(String industry) {
		this.industry = industry;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	
}
