package com.tejait.model;

import java.util.Date;

import jakarta.persistence.*;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="salesreport")
@Data
public class SalesReport {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int slid;
	private int appid;

	//@CreationTimestamp
	@DateTimeFormat(pattern="dd-mm-yyyy")
	@Temporal(TemporalType.DATE)
	private Date date;
	private int orderno;
	private String invoiceno;
	private String partyName;
	private Long partyPhoneNum;
	private int totalAmount;
	private int recievedOrPaidAmount;
	private int balanceAmount;


    }
