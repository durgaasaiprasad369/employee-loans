package com.tejait.dtoDesignPattern;



import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name="person_dtls")
public class PersonDtls {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	String name;
	int age;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="cid")
	CardDtls cardDtls;
}
