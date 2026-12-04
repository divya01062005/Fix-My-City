package com.dcl.fmc.entity;

import java.time.LocalDateTime;

import com.dcl.fmc.enums.Media;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
public class Notifications {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer notificationId;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;
	
	@ManyToOne
	@JoinColumn(name="complaint_id")
	private Complaints complaints;
	
	@Column(nullable = false)
	private String message;
	
	@Column(nullable = false)
	private Boolean isRead;
	
	@Column(nullable = false)
	private LocalDateTime createdAt;
	

}
