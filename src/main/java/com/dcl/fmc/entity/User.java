package com.dcl.fmc.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.dcl.fmc.enums.Role;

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
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer userId;
	@Column(nullable=false)
	private String userName;
	@Column(nullable=false)
	private String email;
	@Column(nullable=false)
	private String phone;
	@Column(nullable=false)
	private String password;
	@Column(nullable=false)
	@Enumerated(EnumType.STRING)
	private Role role;
	private boolean isActive;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	@ManyToOne
	@JoinColumn(name="department_id")
	private Departments departments;
	
	@OneToMany(mappedBy="user")
	private List<Complaints> complaints;
	@OneToMany(mappedBy="user")
	private List<Notifications> notifications;
	
	@OneToMany(mappedBy="user")
	private List<StatusHistory> statusHistory;
	
	@OneToMany(mappedBy="user")
	private List<ComplaintMedia> complaintMedia;
}
