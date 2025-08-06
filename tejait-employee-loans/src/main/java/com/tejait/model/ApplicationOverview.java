package com.tejait.model;

import jakarta.persistence.*;
import lombok.Data;
@Data
public class ApplicationOverview {

	private int appId;
	private String companyName;
	private String city;
	private Long mobile;
	private String mail;
	private Long loanAmt;
	private int tenure;
	private String companyPan;
}
