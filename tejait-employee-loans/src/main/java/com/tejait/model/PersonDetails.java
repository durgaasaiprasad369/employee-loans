package com.tejait.model;

import jakarta.persistence.*;

import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name="personaldetails")
@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PersonDetails {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	String ename;
	String nationality;
	int age;
	String mail;
	String gender;
	int appid;
}
