package com.dcl.fmc.entity;

import java.io.ObjectInputFilter.Status;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import com.dcl.fmc.enums.Priority;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Complaints {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer complaintId;
	
@ManyToOne
@JoinColumn(name="user_id")
private User user;

@ManyToOne
@JoinColumn(name="catagory_id")
private Catagories catagory;

@ManyToOne
@JoinColumn(name="department_id")
private Departments departments;

@ManyToOne
@JoinColumn(name="area_id")
private Areas areas;

@ManyToOne
@JoinColumn(name="assigned_employee_id")
private User assignedEmployeeId;

@Column(nullable = false)
private String title;

@Column(nullable = false)
private  String description;
@Column(nullable = false)
private String address;
@Column(nullable = false)
private Double latitude;
@Column(nullable = false)
private Double longitude;
@Column(nullable = false)
@Enumerated(EnumType.STRING)
private Status status;
@Column(nullable = false)
@Enumerated(EnumType.STRING)
private Priority priority;
@Column(nullable = false)
private LocalDateTime slaDueAt;
@Column(nullable = false)
private LocalDateTime createdAt;
@Column(nullable = false)
private LocalDateTime updatedAt;
@Column(nullable = false)
private LocalDateTime resolvedAt;
@OneToMany(mappedBy = "complaints")
private List<Notifications> notifications;

@OneToMany(mappedBy = "complaints")
private List<Feedback> feedback;

@OneToMany(mappedBy = "complaints")
private List<StatusHistory> statushistory;

@OneToMany(mappedBy = "complaints")
private List<ComplaintMedia> complaintmedia;

}
