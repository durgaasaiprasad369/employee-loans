package com.tejait.model;

import java.util.Date;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="transactions")
@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionHistory {

	@Id
	@GeneratedValue
	private int trid;
	private int appid;
	private Date transactionDate;
	private String activity;
	//private String source;
	private long txnId;
	private String comment;
	private double debtAmt;
	private double creditAmt;
	private String transactionBreakup;
	private String transactionStatus;
	private String instrument;
}
