package com.tejait.model;

import jakarta.persistence.*;

import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="loankyc")
@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class LoanKyc {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int kid;
	private String kycDocumentType;
	private Long proofNum;
	private boolean status;
	@Column(name="app_id")
	private int appid;
	@Transient
	private MultipartFile fileDocument;
}
