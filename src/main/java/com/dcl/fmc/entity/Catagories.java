package com.dcl.fmc.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Catagories {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer catagoryId;
	@Column(unique = true, nullable = false)
	private String catagoryName;
	@ManyToOne
	@JoinColumn(name="department_id")
	private Departments departments;
	private Integer salHours;
	
	private Boolean isActive;
	 @OneToMany(mappedBy = "catagory")
	    private List<Complaints> complaints;
	
}
