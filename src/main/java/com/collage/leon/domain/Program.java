package com.collage.leon.domain;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "programs")
public class Program {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String programName;
	
	@Transient 
	private List<Category> categories;

	private Boolean active;

	public Program() {
	}

	public Long getId() {
		return id;
	}

	public String getProgramName() {
		return programName;
	}

	public void setProgramName(String programName) {
		this.programName = programName;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}

	public void setId(Long id) {
		this.id = id;
	}

}
