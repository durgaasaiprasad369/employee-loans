package com.tejait.dtoDesignPattern;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name="crad_dtls")
public class CardDtls {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int cid;
	String holder;
	long cardnum;
	int cvv;
	int pin;
}
