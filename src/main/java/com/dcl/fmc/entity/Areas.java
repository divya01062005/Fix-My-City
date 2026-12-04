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
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Areas {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer areaId;
	 @Column(nullable = false)
	private String city;
	 @Column(nullable = false)
	private String ward;
	 @Column(nullable = false, length = 6)
	private String pincode;
	@OneToMany(mappedBy = "areas")
	private List<Complaints> complaints;
	
	
	
	

}
