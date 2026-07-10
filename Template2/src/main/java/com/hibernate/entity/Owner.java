package com.hibernate.entity;

import java.util.ArrayList;
import java.util.List;

import com.hibernate.enums.Gender;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "owner_table")
public class Owner {
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name ="First_Name" ,nullable = false)
	private String firstName;

	@Column(name ="Last_Name" ,nullable = false)
	private String lastName;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Gender gender;

	@Column(name ="city" ,nullable = false)
	private String city;

	@Column(name ="state" ,nullable = false)
	private String state;

	@Column(name ="Mobile_Number" ,nullable = false,unique = true,length = 10)
	private String mobileNumber;

	@Column(nullable = false)
	private String emailId;
	
    @OneToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY,orphanRemoval = true,mappedBy = "owner")
	private List<Pet> petList= new ArrayList<>();


}
