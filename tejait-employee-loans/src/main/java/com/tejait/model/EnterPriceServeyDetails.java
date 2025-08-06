package com.tejait.model;
import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="enterprice_servey_details")
@Data
@Setter@Getter@AllArgsConstructor
@NoArgsConstructor@ToString
public class EnterPriceServeyDetails {

	@Id
	@GeneratedValue
	private int epid;
	private int year;
    private String industryaggregation;
    private int industrycode;
    private String industryname;
    private String units;
    private String variablecode;
    private String variablename;
    private String variablecategory;
    private String value;
    private String industrycodedivision;
}
