package com.hibernate.entity;


import java.time.LocalDate;

import com.hibernate.enums.Gender;
import com.hibernate.enums.PetType;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "pet_table")
public class Pet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name ="name" ,nullable = false)
	private String name;

	@Column(nullable = false)
	private LocalDate birthDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Gender gender;

	@Column(nullable = false)
	private PetType type;

	@ManyToOne(fetch = FetchType.LAZY,optional = false)
	@JoinColumn(name="owner_id",referencedColumnName = "id",nullable = false)
	private Owner owner;

	
}

