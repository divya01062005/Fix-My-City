package com.dcl.fmc.entity;

import java.time.LocalDateTime;

import com.dcl.fmc.enums.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StatusHistory {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer historyId;
	
	@ManyToOne
	@JoinColumn(name="complaint_id")
	private Complaints complaints;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;
	
	@Enumerated(EnumType.STRING)
	@Column(name="old_status",nullable=false)
	private Status oldStatus;
	
	
	@Enumerated(EnumType.STRING)
	@Column(name="new_status",nullable=false)
	private Status newStatus;
	
	private String remarks;
	
	@Column(nullable = false)
	private LocalDateTime changedAt;
	

}
