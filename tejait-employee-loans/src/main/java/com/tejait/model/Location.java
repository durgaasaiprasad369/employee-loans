package com.tejait.model;

import jakarta.persistence.*;
import org.springframework.web.multipart.MultipartFile;

@Entity
@Table(name="location_tbl")
public class Location {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	@Transient
	String locationName;
	String longitude;
	String lattitude;
	
	@Transient
	MultipartFile file;
	
}
