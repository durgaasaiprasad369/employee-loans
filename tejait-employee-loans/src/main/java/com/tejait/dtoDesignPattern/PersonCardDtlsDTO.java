package com.tejait.dtoDesignPattern;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PersonCardDtlsDTO {
	String name;
	int age;
	String holder;
	long cardnum;
}
