package com.dcl.fmc.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Departments {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer departmentId;
	@Column(nullable=false)
	private String departmentName;
	@Column(nullable=false)
	private String contactEmail;
	private boolean isActive;
	private LocalDateTime createdAt;
	@OneToMany(mappedBy="departments")
	private List<User> user;
	@OneToMany(mappedBy="departments")
	private List<Catagories> catagories;
	@OneToMany(mappedBy="departments")
	private List<Complaints> complaints;
}
