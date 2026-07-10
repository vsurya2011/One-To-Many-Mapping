package com.hibernate.dto;

import java.time.LocalDate;
import java.util.Objects;

import com.hibernate.enums.Gender;
import com.hibernate.enums.PetType;
import lombok.Data;

@Data
public class PetDTO {
	private int id;
	private String name;
	private LocalDate birthDate;
	private Gender gender;
	private PetType type;
	private OwnerDTO ownerDTO;
}
